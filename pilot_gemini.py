"""Direct Gemini API pilot; public Petclinic requirement only. No agent harness."""

import json
import socket
import sys
import time
from datetime import datetime, timezone
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

MODEL = "gemini-3.5-flash-lite"  # 3.8 returned HTTP 503; 3.6 had 2/3 pilot calls time out.
URL = f"https://generativelanguage.googleapis.com/v1beta/models/{MODEL}:generateContent"
KEY_PATH = Path.home() / ".config/testing-paper/gemini.key"
REQUIREMENT = (
    "PC-01, Spring Petclinic REST OpenAPI at commit "
    "e1987d2b4715b30f8b97050b3a399fdcadf92cb3: "
    "GET /v2/owners accepts optional page (zero-based, minimum 0, default 0) "
    "and size (minimum 1, maximum 100, default 20). "
    "Valid requests return 200 with an owner page; invalid parameters return 400."
)
SCHEMA = (
    'Return JSON object with "tests" array. Each test needs "id", "rule_ids" (array), '
    '"rule_basis", "precondition", "input", "expected_status", "requirement_id". '
    'Use empty rule_ids and null rule_basis when no rule is justified. No invented behavior.'
)
CONDITIONS = {
    "B0": "Generate functional test cases.",
    "B1": "Use only Boundary Value Analysis to design test cases. Do not apply another named technique.",
    "I": (
        "Select applicable techniques among Equivalence Partitioning, Boundary Value Analysis, "
        "Decision Table Testing, and State Transition Testing; derive explicit rules with IDs, "
        "generate tests from them, reconcile duplicates, and link each test to its rule. "
        "Do not apply techniques unsupported by the requirement."
    ),
}
RULE_SCHEMA = {
    "type": "object", "properties": {"rules": {"type": "array", "items": {
        "type": "object", "properties": {
            "id": {"type": "string"}, "technique": {"type": "string"},
            "description": {"type": "string"}, "expected_status": {"type": "integer"},
            "evidence": {"type": "string"},
        }, "required": ["id", "technique", "description", "expected_status", "evidence"],
    }}}, "required": ["rules"],
}
TEST_SCHEMA = {
    "type": "object", "properties": {"tests": {"type": "array", "items": {
        "type": "object", "properties": {
            "id": {"type": "string"}, "rule_ids": {"type": "array", "items": {"type": "string"}},
            "rule_basis": {"type": ["string", "null"]}, "precondition": {"type": "string"},
            "input": {"type": "object", "properties": {
                "method": {"type": "string"}, "path": {"type": "string"},
                "query_parameters": {"type": "object", "properties": {
                    "page": {"type": "string"}, "size": {"type": "string"},
                }},
            }, "required": ["method", "path", "query_parameters"]},
            "expected_status": {"type": "integer"},
            "requirement_id": {"type": "string", "enum": ["PC-01"]},
        }, "required": ["id", "rule_ids", "rule_basis", "precondition", "input", "expected_status", "requirement_id"],
    }}}, "required": ["tests"],
}


def run(condition, key, prompt=None, output_key="tests"):
    if prompt is None:
        prompt = f"{REQUIREMENT}\n\n{CONDITIONS[condition]}\n\n{SCHEMA}"
    body = {
        "contents": [{"role": "user", "parts": [{"text": prompt}]}],
        "generationConfig": {
            "thinkingConfig": {"thinkingLevel": "LOW"},
            "responseMimeType": "application/json",
            "responseJsonSchema": RULE_SCHEMA if output_key == "rules" else TEST_SCHEMA,
            "maxOutputTokens": 4096,
        },
    }
    request = Request(
        URL,
        data=json.dumps(body).encode("utf-8"),
        headers={"Content-Type": "application/json", "x-goog-api-key": key},
    )
    start = time.monotonic()
    result = None
    try:
        with urlopen(request, timeout=90) as response:
            result = json.load(response)
        text = "".join(
            part.get("text", "")
            for part in result.get("candidates", [{}])[0].get("content", {}).get("parts", [])
        )
        items = json.loads(text)[output_key]
        if not isinstance(items, list):
            raise ValueError(f"{output_key} must be an array")
        status = "ok"
    except HTTPError as error:
        result = {"http_status": error.code}  # Never persist response headers or credentials.
        status = "error"
    except (URLError, socket.timeout, ValueError, KeyError, TypeError) as error:
        if result is None:
            result = {"error": type(error).__name__, "detail": str(error)}
        else:
            result["pilot_parse_error"] = {"type": type(error).__name__, "detail": str(error)}
        status = "error"
    return {
        "status": status,
        "condition": condition,
        "model_requested": MODEL,
        "timestamp_utc": datetime.now(timezone.utc).isoformat(),
        "request_body": body,
        "duration_seconds": round(time.monotonic() - start, 3),
        "response": result,
    }


def call_with_retry(condition, key, **kwargs):
    attempts = []
    for attempt in range(2):
        record = run(condition, key, **kwargs)
        attempts.append({
            "status": record["status"],
            "http_status": record["response"].get("http_status"),
            "duration_seconds": record["duration_seconds"],
        })
        if record["response"].get("http_status") not in (429, 503) or attempt:
            break
        time.sleep(2)
    record["attempts"] = attempts
    return record


def model_text(response):
    return "".join(p.get("text", "") for p in response["candidates"][0]["content"]["parts"])


def main():
    assert len(CONDITIONS) == 3 and len(set(CONDITIONS)) == 3
    assert all(CONDITIONS[name] and SCHEMA for name in CONDITIONS)
    assert "Equivalence Partitioning" not in CONDITIONS["B1"]
    assert TEST_SCHEMA["properties"]["tests"]["items"]["properties"]["requirement_id"]["enum"] == ["PC-01"]
    assert model_text({"candidates": [{"content": {"parts": [{"text": "ok"}]}}]}) == "ok"
    if "--self-check" in sys.argv:
        print("pilot configuration checks passed")
        return
    key = KEY_PATH.read_text().strip()
    if not key:
        raise ValueError("Empty API key file")
    # ponytail: one public requirement; expand after human rubric review.
    selected = list(CONDITIONS)
    if len(sys.argv) == 3 and sys.argv[1] == "--condition" and sys.argv[2] in CONDITIONS:
        selected = [sys.argv[2]]
    elif len(sys.argv) > 1:
        raise ValueError("Usage: pilot_gemini.py [--self-check | --condition B0|B1|I]")
    folder = Path("pilot_results") / datetime.now(timezone.utc).strftime("%Y%m%dT%H%M%SZ")
    folder.mkdir(parents=True, exist_ok=False)
    for condition in selected:
        if condition == "I":
            stage1_prompt = (
                f"{REQUIREMENT}\n\nIdentify applicable techniques among Equivalence Partitioning, "
                "Boundary Value Analysis, Decision Table Testing, and State Transition Testing. "
                "Return JSON object with 'rules' array; each rule has id, technique, description, "
                "expected_status, and evidence (exact phrase from requirement). Do not invent "
                "states or conditions absent from requirement. No test cases yet."
            )
            stage1 = call_with_retry("I", key, prompt=stage1_prompt, output_key="rules")
            (folder / "PC-01_I_rules.json").write_text(json.dumps(stage1, ensure_ascii=False, indent=2) + "\n")
            if stage1["status"] != "ok":
                print("I stage 1 failed; see", folder / "PC-01_I_rules.json")
                continue
            rules = json.loads(model_text(stage1["response"]))["rules"]
            stage2_prompt = (
                f"{REQUIREMENT}\n\nCandidate rules from stage 1 (not human-validated): "
                f"{json.dumps(rules, ensure_ascii=False)}\n\nGenerate tests covering applicable rules. "
                "Reconcile duplicate tests and link each test to a real rule ID above. " + SCHEMA
            )
            record = call_with_retry("I", key, prompt=stage2_prompt)
            record["stage1_file"] = "PC-01_I_rules.json"
            if record["status"] == "ok":
                tests = json.loads(model_text(record["response"]))["tests"]
                ids = {rule["id"] for rule in rules}
                if any(
                    not isinstance(test.get("rule_ids"), list)
                    or not test["rule_ids"]
                    or any(rule_id not in ids for rule_id in test["rule_ids"])
                    for test in tests
                ):
                    record["status"] = "invalid_rule_link"
        else:
            record = call_with_retry(condition, key)
        (folder / f"PC-01_{condition}.json").write_text(
            json.dumps(record, ensure_ascii=False, indent=2) + "\n"
        )
        print(condition, record["status"], sum(a["duration_seconds"] for a in record["attempts"]), "seconds")
    print("Saved:", folder)


if __name__ == "__main__":
    main()
