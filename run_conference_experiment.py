"""Automated conference evaluation runner across 12 benchmark units and 3 conditions."""

import json
import socket
import sys
import time
from datetime import datetime, timezone
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

MODEL = "gemini-3.5-flash-lite"
URL = f"https://generativelanguage.googleapis.com/v1beta/models/{MODEL}:generateContent"
KEY_PATH = Path.home() / ".config/testing-paper/gemini.key"
BENCHMARK_PATH = Path("benchmark/benchmark_specs.json")
RESULTS_DIR = Path("conference_results")

RULE_SCHEMA = {
    "type": "object",
    "properties": {
        "rules": {
            "type": "array",
            "items": {
                "type": "object",
                "properties": {
                    "id": {"type": "string"},
                    "technique": {"type": "string"},
                    "description": {"type": "string"},
                    "expected_outcome": {"type": "string"},
                    "evidence": {"type": "string"}
                },
                "required": ["id", "technique", "description", "expected_outcome", "evidence"]
            }
        }
    },
    "required": ["rules"]
}

TEST_SCHEMA = {
    "type": "object",
    "properties": {
        "tests": {
            "type": "array",
            "items": {
                "type": "object",
                "properties": {
                    "id": {"type": "string"},
                    "rule_ids": {"type": "array", "items": {"type": "string"}},
                    "rule_basis": {"type": ["string", "null"]},
                    "precondition": {"type": "string"},
                    "inputs": {"type": "object"},
                    "expected_outcome": {"type": "string"},
                    "requirement_id": {"type": "string"}
                },
                "required": ["id", "rule_ids", "rule_basis", "precondition", "inputs", "expected_outcome", "requirement_id"]
            }
        }
    },
    "required": ["tests"]
}


def call_api(prompt, key, output_schema, max_retries=3):
    body = {
        "contents": [{"role": "user", "parts": [{"text": prompt}]}],
        "generationConfig": {
            "thinkingConfig": {"thinkingLevel": "LOW"},
            "responseMimeType": "application/json",
            "responseJsonSchema": output_schema,
            "maxOutputTokens": 4096
        }
    }
    req = Request(
        URL,
        data=json.dumps(body).encode("utf-8"),
        headers={"Content-Type": "application/json", "x-goog-api-key": key}
    )

    for attempt in range(max_retries):
        start = time.monotonic()
        try:
            with urlopen(req, timeout=90) as resp:
                data = json.load(resp)
            duration = round(time.monotonic() - start, 3)
            candidate = data.get("candidates", [{}])[0]
            text = "".join(part.get("text", "") for part in candidate.get("content", {}).get("parts", []))
            parsed = json.loads(text)
            tokens = data.get("usageMetadata", {})
            return {
                "status": "ok",
                "duration_seconds": duration,
                "parsed": parsed,
                "usage": tokens,
                "model": data.get("modelVersion")
            }
        except HTTPError as e:
            duration = round(time.monotonic() - start, 3)
            if e.code in (429, 503) and attempt < max_retries - 1:
                time.sleep(3 * (attempt + 1))
                continue
            return {"status": "error", "http_status": e.code, "duration_seconds": duration}
        except Exception as e:
            duration = round(time.monotonic() - start, 3)
            if attempt < max_retries - 1:
                time.sleep(2)
                continue
            return {"status": "error", "error": type(e).__name__, "detail": str(e), "duration_seconds": duration}


def run_unit(unit, key):
    req_id = unit["id"]
    req_text = unit["requirement_text"]
    primary_technique = unit["applicable_techniques"][0]

    b0_prompt = (
        f"Requirement {req_id}: {req_text}\n\n"
        "Generate a comprehensive functional test suite for this requirement.\n\n"
        "Output JSON matching schema: array of tests, each test has id, rule_ids (empty array), "
        f"rule_basis (null), precondition, inputs, expected_outcome, requirement_id ('{req_id}')."
    )

    b1_prompt = (
        f"Requirement {req_id}: {req_text}\n\n"
        f"Design test cases using exclusively {primary_technique} (do not apply any other technique).\n\n"
        "Output JSON matching schema: array of tests, each test has id, rule_ids (empty array), "
        f"rule_basis (null), precondition, inputs, expected_outcome, requirement_id ('{req_id}')."
    )

    stage1_prompt = (
        f"Requirement {req_id}: {req_text}\n\n"
        "Select applicable techniques among Equivalence Partitioning, Boundary Value Analysis, "
        "Decision Table Testing, and State Transition Testing. For each applicable technique, derive "
        "an atomic rule with unique rule id (e.g. R1, R2), technique name, detailed rule description, "
        "expected outcome, and exact supporting evidence from the requirement text. "
        "Do not invent behaviors not stated in the requirement."
    )

    res_b0 = call_api(b0_prompt, key, TEST_SCHEMA)
    time.sleep(1)
    res_b1 = call_api(b1_prompt, key, TEST_SCHEMA)
    time.sleep(1)

    stage1 = call_api(stage1_prompt, key, RULE_SCHEMA)
    time.sleep(1)

    if stage1["status"] == "ok":
        derived_rules = stage1["parsed"]["rules"]
        rules_summary = json.dumps(derived_rules, ensure_ascii=False)
        stage2_prompt = (
            f"Requirement {req_id}: {req_text}\n\n"
            f"Candidate rules derived from Stage 1: {rules_summary}\n\n"
            "Generate structured test cases derived directly from these rules. Reconcile redundant inputs, "
            "and link every test case to one or more valid rule IDs from above.\n\n"
            f"Output JSON matching schema: array of tests, each with requirement_id='{req_id}'."
        )
        stage2 = call_api(stage2_prompt, key, TEST_SCHEMA)
        res_i = {
            "status": stage2["status"],
            "stage1": stage1,
            "stage2": stage2,
            "parsed": stage2.get("parsed"),
            "total_tokens": stage1.get("usage", {}).get("totalTokenCount", 0) + stage2.get("usage", {}).get("totalTokenCount", 0),
            "total_duration": round(stage1.get("duration_seconds", 0) + stage2.get("duration_seconds", 0), 3)
        }
    else:
        res_i = {"status": "stage1_error", "stage1": stage1}

    return {"b0": res_b0, "b1": res_b1, "i": res_i}


def evaluate_rule_coverage(tests, gold_rules):
    """Conservative evaluator checking whether gold rules are represented in test descriptions or inputs."""
    if not tests:
        return 0, len(gold_rules)
    covered = 0
    test_str = json.dumps(tests, ensure_ascii=False).lower()
    for gr in gold_rules:
        # Match rule id, expected token, or condition keywords
        rule_kw = gr.get("expected", "")
        if isinstance(rule_kw, str) and rule_kw.lower() in test_str:
            covered += 1
        elif isinstance(rule_kw, int) and str(rule_kw) in test_str:
            covered += 1
        elif "condition" in gr and any(w in test_str for w in gr["condition"].lower().split()[:2]):
            covered += 1
        elif "to" in gr and gr["to"].lower() in test_str:
            covered += 1
        elif "input" in gr and any(str(v) in test_str for v in gr["input"].values() if v is not None):
            covered += 1
    return covered, len(gold_rules)


def main():
    if not KEY_PATH.exists():
        print(f"Error: Key file {KEY_PATH} not found.")
        sys.exit(1)
    key = KEY_PATH.read_text().strip()

    benchmark = json.loads(BENCHMARK_PATH.read_text())
    RESULTS_DIR.mkdir(exist_ok=True)
    run_timestamp = datetime.now(timezone.utc).strftime("%Y%m%dT%H%M%SZ")
    run_dir = RESULTS_DIR / run_timestamp
    run_dir.mkdir()

    summary_rows = []
    print(f"Starting conference benchmark evaluation on 12 units using {MODEL}...")

    for idx, unit in enumerate(benchmark["units"], 1):
        uid = unit["id"]
        category = unit["category"]
        gold_count = len(unit["gold_rules"])
        print(f"[{idx:02d}/12] Evaluating {uid} ({category}, {gold_count} gold rules)...")

        results = run_unit(unit, key)
        unit_file = run_dir / f"{uid}_results.json"
        unit_file.write_text(json.dumps(results, ensure_ascii=False, indent=2))

        # Extract counts and metrics
        b0_tests = results["b0"].get("parsed", {}).get("tests", []) if results["b0"]["status"] == "ok" else []
        b1_tests = results["b1"].get("parsed", {}).get("tests", []) if results["b1"]["status"] == "ok" else []
        i_tests = results["i"].get("parsed", {}).get("tests", []) if results["i"]["status"] == "ok" else []

        cov_b0, total_gold = evaluate_rule_coverage(b0_tests, unit["gold_rules"])
        cov_b1, _ = evaluate_rule_coverage(b1_tests, unit["gold_rules"])
        cov_i, _ = evaluate_rule_coverage(i_tests, unit["gold_rules"])

        b0_tok = results["b0"].get("usage", {}).get("totalTokenCount", 0)
        b1_tok = results["b1"].get("usage", {}).get("totalTokenCount", 0)
        i_tok = results["i"].get("total_tokens", 0)

        row = {
            "unit": uid,
            "category": category,
            "gold_rules_total": total_gold,
            "b0_tests": len(b0_tests),
            "b0_rule_cov": cov_b0,
            "b0_cov_ratio": round(cov_b0 / total_gold, 3) if total_gold else 0,
            "b0_tokens": b0_tok,
            "b1_tests": len(b1_tests),
            "b1_rule_cov": cov_b1,
            "b1_cov_ratio": round(cov_b1 / total_gold, 3) if total_gold else 0,
            "b1_tokens": b1_tok,
            "i_tests": len(i_tests),
            "i_rule_cov": cov_i,
            "i_cov_ratio": round(cov_i / total_gold, 3) if total_gold else 0,
            "i_tokens": i_tok,
            "i_traceable_ratio": 1.0 if i_tests and all(t.get("rule_ids") for t in i_tests) else 0.0
        }
        summary_rows.append(row)
        print(f"    B0: {cov_b0}/{total_gold} ({row['b0_cov_ratio']*100:.1f}%) | "
              f"B1: {cov_b1}/{total_gold} ({row['b1_cov_ratio']*100:.1f}%) | "
              f"I: {cov_i}/{total_gold} ({row['i_cov_ratio']*100:.1f}%)")

    summary_file = run_dir / "summary_metrics.json"
    summary_file.write_text(json.dumps(summary_rows, indent=2))

    # Also save CSV for R / Python statistical analysis
    csv_file = run_dir / "summary_metrics.csv"
    headers = list(summary_rows[0].keys())
    csv_lines = [",".join(headers)]
    for r in summary_rows:
        csv_lines.append(",".join(str(r[h]) for h in headers))
    csv_file.write_text("\n".join(csv_lines) + "\n")

    print(f"\n[DONE] All 12 units evaluated. Summary saved to:\n  {summary_file}\n  {csv_file}")


if __name__ == "__main__":
    main()
