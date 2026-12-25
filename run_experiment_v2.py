"""V2 independent-unit experiment. Dry-run default; no legacy files modified."""
import argparse
import fcntl
import hashlib
import importlib
import json
import math
import os
import random
import re
import shutil
import tempfile
import time
from datetime import datetime, timezone
from email.utils import parsedate_to_datetime
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

KEY_PATH = Path.home() / ".config/testing-paper/gemini.key"
CONDITIONS = ("B0", "B1", "B2", "I")


class ArtifactValidationError(ValueError):
    """A returned artifact failed a declared contract, not an evaluator crash."""


RULE_SCHEMA = {"type": "object", "additionalProperties": False, "required": ["rules"], "properties": {
    "rules": {"type": "array", "minItems": 1, "items": {"type": "object", "additionalProperties": False,
        "required": ["id", "technique", "description", "expected_outcome", "evidence"],
        "properties": {k: {"type": "string", "minLength": 1} for k in
                       ("id", "technique", "description", "expected_outcome", "evidence")}}}}}


def reserve_global_request(path):
    """Process-safe, durable reservation. A crash consumes its slot conservatively."""
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("a+") as stream:
        fcntl.flock(stream.fileno(), fcntl.LOCK_EX)
        stream.seek(0)
        text = stream.read()
        data = strict_json(text) if text else {"authorized_limit": 400, "reserved": 0}
        if data["authorized_limit"] != 400 or data["reserved"] >= 400:
            return False
        data["reserved"] += 1
        stream.seek(0)
        stream.truncate()
        json.dump(data, stream)
        stream.flush()
        os.fsync(stream.fileno())
    return True


def assess_payload(evaluator, unit_id, payload, rules):
    quality = evaluator.evaluate_suite(unit_id, payload["tests"], rules=rules)
    # Primary measurement must not reward or penalize an optional rule-ID artifact.
    semantic_tests = [dict(t, rule_ids=[]) for t in payload["tests"]]
    semantic = evaluator.evaluate_suite(unit_id, semantic_tests)
    quality["semantic_only"] = semantic
    quality["metrics"] = {
        "validated_rule_coverage": {"numerator": len(semantic["covered_rule_ids"]), "denominator": semantic["total_gold_rules"]},
        "valid_test_rate": {"numerator": semantic["valid_tests"], "denominator": semantic["total_tests"]},
        "strict_artifact_validity": {"numerator": quality["valid_tests"], "denominator": quality["total_tests"]}}
    if rules is not None:
        allowed = {r["id"] for r in rules}
        linked = sum(bool(t["rule_ids"]) and set(t["rule_ids"]) <= allowed for t in payload["tests"])
        quality["metrics"]["structural_traceability"] = {"numerator": linked, "denominator": len(payload["tests"])}
    return quality


def atomic_json(path, value, secret=""):
    """Replace only complete JSON; fsync before rename. Redact key even if server echoes it."""
    path = Path(path)
    text = json.dumps(value, ensure_ascii=False, indent=2, allow_nan=False)
    if secret:
        text = text.replace(secret, "[REDACTED]")
    fd, temporary = tempfile.mkstemp(dir=path.parent, prefix=".pending-")
    try:
        with os.fdopen(fd, "w") as stream:
            stream.write(text + "\n")
            stream.flush()
            os.fsync(stream.fileno())
        os.replace(temporary, path)
    finally:
        if os.path.exists(temporary):
            os.unlink(temporary)


def strict_json(text):
    def pairs(items):
        result = {}
        for key, value in items:
            if key in result:
                raise ValueError("duplicate JSON key")
            result[key] = value
        return result
    def constant(value):
        raise ValueError("nonfinite JSON number")
    def finite_float(value):
        result = float(value)
        if not math.isfinite(result):
            raise ValueError("nonfinite JSON exponent")
        return result
    return json.loads(text, object_pairs_hook=pairs, parse_constant=constant, parse_float=finite_float)


def validate(value, schema):
    """Small explicit JSON-schema subset. Unsupported keywords fail closed, never repair."""
    supported = {"type", "properties", "required", "additionalProperties", "items", "enum", "const",
                 "minItems", "maxItems", "minLength", "maxLength", "minimum", "maximum", "pattern",
                 "description", "title", "$schema", "anyOf", "oneOf", "uniqueItems", "format"}
    if isinstance(schema, bool):
        if not schema:
            raise ValueError("schema forbids value")
        return
    if set(schema) - supported:
        raise RuntimeError("unsupported schema keywords: " + ",".join(sorted(set(schema) - supported)))
    for union in ("anyOf", "oneOf"):
        if union in schema:
            matches = 0
            for branch in schema[union]:
                try:
                    validate(value, branch)
                    matches += 1
                except ValueError:
                    pass
            if not matches or (union == "oneOf" and matches != 1):
                raise ValueError("schema union mismatch")
    types = {"object": isinstance(value, dict), "array": isinstance(value, list),
             "string": isinstance(value, str), "integer": type(value) is int,
             "number": type(value) is int or type(value) is float and math.isfinite(value),
             "boolean": type(value) is bool, "null": value is None}
    expected = schema.get("type", list(types))
    if isinstance(expected, str):
        expected = [expected]
    if any(t not in types for t in expected):
        raise RuntimeError("unsupported schema type")
    if not any(types[t] for t in expected):
        raise ValueError("schema type mismatch")
    def equal(left, right):
        return left == right and (type(left) is type(right) or type(left) in (int, float) and type(right) in (int, float))
    if "enum" in schema and not any(equal(value, option) for option in schema["enum"]):
        raise ValueError("schema enum mismatch")
    if "const" in schema and not equal(value, schema["const"]):
        raise ValueError("schema const mismatch")
    if isinstance(value, dict):
        if set(schema.get("required", [])) - value.keys():
            raise ValueError("missing required fields")
        properties = schema.get("properties", {})
        for key, item in value.items():
            validate(item, properties.get(key, schema.get("additionalProperties", True)))
    if isinstance(value, list):
        if len(value) < schema.get("minItems", 0) or len(value) > schema.get("maxItems", float("inf")):
            raise ValueError("array length mismatch")
        if schema.get("uniqueItems") and len({json.dumps(v, sort_keys=True) for v in value}) != len(value):
            raise ValueError("duplicate items")
        for item in value:
            validate(item, schema.get("items", True))
    if "format" in schema and schema["format"] != "date":
        raise RuntimeError("unsupported schema format")
    if isinstance(value, str):
        if schema.get("format") == "date":
            if not re.fullmatch(r"\d{4}-\d{2}-\d{2}", value):
                raise ValueError("invalid date")
            datetime.strptime(value, "%Y-%m-%d")
        if len(value) < schema.get("minLength", 0) or len(value) > schema.get("maxLength", float("inf")):
            raise ValueError("string length mismatch")
        if "pattern" in schema and not re.search(schema["pattern"], value):
            raise ValueError("string pattern mismatch")
    if type(value) in (int, float):
        if (type(value) is float and not math.isfinite(value)) or value < schema.get("minimum", -float("inf")) or value > schema.get("maximum", float("inf")):
            raise ValueError("number bound mismatch")


def retry_after(value):
    try:
        seconds = float(value)
    except (ValueError, TypeError):
        try:
            seconds = parsedate_to_datetime(value).timestamp() - time.time()
        except (ValueError, TypeError, OverflowError):
            return None
    return max(0, seconds) if math.isfinite(seconds) else None


def transport(prompt, schema, config, key):
    body = {"contents": [{"role": "user", "parts": [{"text": prompt}]}],
            "generationConfig": {"responseMimeType": "application/json", "responseJsonSchema": schema,
                                 "maxOutputTokens": config["max_output_tokens"], "temperature": config["temperature"]}}
    request = Request(f'https://generativelanguage.googleapis.com/v1beta/models/{config["model"]}:generateContent',
                      data=json.dumps(body).encode(), headers={"Content-Type": "application/json", "x-goog-api-key": key})
    try:
        with urlopen(request, timeout=config["timeout"]) as response:
            return {"http_status": response.status, "body": response.read().decode("utf-8", errors="replace"),
                    "retry_after": response.headers.get("Retry-After")}
    except HTTPError as error:
        return {"http_status": error.code, "body": error.read().decode("utf-8", errors="replace"),
                "retry_after": error.headers.get("Retry-After")}
    except (URLError, TimeoutError, OSError) as error:
        return {"network_error": type(error).__name__}


def prompt_for(unit, condition, schema, rules=None):
    base = f'Requirement {unit["id"]}: {unit["requirement_text"]}\n'
    if condition != "rules":
        from evaluate_v2 import interface_notes
        base += "Executable interface conventions (shared by all conditions): " + interface_notes(unit["id"]) + "\n"
    if condition == "rules":
        instruction = ("Select applicable techniques among EP, BVA, DTT and STT. Derive atomic rules with unique IDs, "
                       "technique, description, expected_outcome and verbatim requirement evidence. "
                       "Each evidence value must be ONE contiguous, character-for-character substring of the requirement. "
                       "Do not join separate clauses, paraphrase, add quote marks or use ellipses. Do not invent behavior.")
    elif condition == "I":
        instruction = ("Generate tests from supplied rules. Reconcile redundant inputs and link each test to valid rule IDs.\n"
                       "Candidate rules: " + json.dumps(rules, ensure_ascii=False))
    else:
        instruction = {"B0": "Generate a comprehensive functional test suite.",
                       "B1": f'Design tests using exclusively {unit["applicable_techniques"][0]} (primary technique).',
                       "B2": "In this single response, apply all applicable techniques among EP, BVA, DTT and STT to design tests."}[condition]
        instruction += " Use empty rule_ids and null rule_basis if those fields are present; no separate rule derivation stage."
    return base + instruction + "\nReturn JSON exactly matching this schema. Do not repair or infer missing requirements.\n" + json.dumps(schema, ensure_ascii=False, sort_keys=True)


class Runner:
    def __init__(self, directory, config, key, send=transport, sleep=time.sleep):
        self.directory, self.config, self.key = Path(directory), config, key
        self.send, self.sleep, self.calls = send, sleep, 0
        self.service_failures = 0
        self.circuit_open = False
        self.circuit_reason = "service_circuit_open"

    def call(self, job_id, stage, prompt, schema, assess=None):
        for retry in range(self.config["retries"] + 1):
            if self.circuit_open:
                return {"status": self.circuit_reason, "quality": None}
            if self.calls >= self.config["max_calls"]:
                return {"status": "budget_exhausted", "quality": None}
            if self.config.get("budget_ledger") and not reserve_global_request(self.config["budget_ledger"]):
                return {"status": "global_budget_exhausted", "quality": None}
            self.calls += 1
            path = self.directory / f"attempt-{self.calls:06d}.json"
            record = {"call": self.calls, "job_id": job_id, "stage": stage, "retry": retry,
                      "prompt": prompt, "schema": schema, "status": "started", "quality": None,
                      "started_utc": datetime.now(timezone.utc).isoformat()}
            atomic_json(path, record, self.key)  # crash leaves intent and consumed budget visible
            start = time.monotonic()
            try:
                response = self.send(prompt, schema, self.config, self.key)
            except Exception as error:
                response = {"transport_error": type(error).__name__}
            record.update(response=response, duration_seconds=time.monotonic() - start)
            status = response.get("http_status")
            retryable = False
            if "network_error" in response or "transport_error" in response:
                record["status"] = "network_error"
                retryable = "network_error" in response
            elif not isinstance(status, int) or not 200 <= status < 300:
                record["status"] = "http_error"
                retryable = status in (408, 429, 500, 502, 503, 504)
            else:
                try:
                    envelope = strict_json(response["body"])
                    record["usage"] = envelope.get("usageMetadata", {})
                    record["model_version"] = envelope.get("modelVersion")
                    parts = envelope["candidates"][0]["content"]["parts"]
                    text = "".join(part.get("text", "") for part in parts if not part.get("thought"))
                    record["parsed"] = strict_json(text)
                except (ValueError, KeyError, IndexError, TypeError, AttributeError):
                    record["status"] = "malformed_json"
                else:
                    try:
                        validate(record["parsed"], schema)
                    except ValueError:
                        record["status"] = "schema_error"
                    except RuntimeError as error:
                        record.update(status="dependency_error", dependency=str(error))
                    else:
                        record["status"] = "ok"
                        if assess:
                            try:
                                record["quality"] = assess(record["parsed"])
                            except ArtifactValidationError as error:
                                record.update(status="artifact_validation_error", error_detail=str(error), quality=None)
                            except Exception as error:
                                record.update(status="evaluation_error", evaluation_error=type(error).__name__,
                                              error_detail=str(error), quality=None)
            if status in (429, 500, 502, 503, 504) or "network_error" in response:
                self.service_failures += 1
            else:
                self.service_failures = 0
            if self.service_failures >= self.config.get("max_consecutive_service_errors", 6):
                self.circuit_open = True
            if status in (400, 401, 403, 404):
                self.circuit_open = True
                self.circuit_reason = "configuration_circuit_open"
            delay = retry_after(response.get("retry_after"))
            if delay is None:
                delay = min(2 ** retry, self.config["max_retry_wait"])
            will_retry = (not self.circuit_open and retryable and retry < self.config["retries"] and self.calls < self.config["max_calls"]
                          and delay <= self.config["max_retry_wait"])
            record.update(will_retry=will_retry, retry_delay_seconds=delay if will_retry else None)
            atomic_json(path, record, self.key)  # persist response BEFORE sleeping/retrying
            if not will_retry:
                return {"status": record["status"], "quality": record["quality"],
                        "parsed": record.get("parsed"), "last_attempt": path.name}
            self.sleep(delay)
        raise AssertionError("unreachable")


def schedule(units, repeats, seed):
    jobs = [{"unit": unit["id"], "repeat": repeat, "condition": condition}
            for unit in units for repeat in range(1, repeats + 1) for condition in CONDITIONS]
    random.Random(seed).shuffle(jobs)
    return [dict(job, job_id=f"job-{index:06d}") for index, job in enumerate(jobs, 1)]


def run_jobs(directory, config, units, jobs, evaluator, schemas, key, send=transport, sleep=time.sleep):
    runner = Runner(directory, config, key, send, sleep)
    by_id = {unit["id"]: unit for unit in units}
    for job in jobs:
        unit, condition = by_id[job["unit"]], job["condition"]
        schema, rules = schemas[unit["id"]], None
        result = dict(job, quality=None)
        if condition == "I":
            def check_rules(payload):
                values = payload["rules"]
                if len({r["id"] for r in values}) != len(values):
                    raise ArtifactValidationError("Duplicate derived rule IDs")
                if any(r["evidence"] not in unit["requirement_text"] for r in values):
                    raise ArtifactValidationError("Rule evidence is not a verbatim requirement substring")
                return None
            stage1 = runner.call(job["job_id"], "rules", prompt_for(unit, "rules", RULE_SCHEMA), RULE_SCHEMA, check_rules)
            result["stage1"] = stage1
            if stage1["status"] != "ok":
                result["status"] = "stage1_" + stage1["status"]
                atomic_json(Path(directory) / (job["job_id"] + ".json"), result, key)
                continue
            rules = stage1["parsed"]["rules"]
        outcome = runner.call(job["job_id"], "tests", prompt_for(unit, condition, schema, rules), schema,
                               lambda payload: assess_payload(evaluator, unit["id"], payload, rules))
        result.update(outcome)
        atomic_json(Path(directory) / (job["job_id"] + ".json"), result, key)
    return runner.calls


def main(argv=None):
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--execute", action="store_true", help="Allow API calls; otherwise plan only, no key read")
    parser.add_argument("--benchmark", type=Path, default=Path("benchmark/benchmark_specs.json"))
    parser.add_argument("--output", type=Path, help="New directory only; never resume/overwrite")
    parser.add_argument("--units", nargs="+", help="Exact unit IDs; development subset, not confirmatory")
    parser.add_argument("--repeats", type=int, default=3)
    parser.add_argument("--max-calls", type=int, default=0, help="Hard ceiling INCLUDING retries; execute requires > 0")
    parser.add_argument("--seed", type=int, default=20261119)
    parser.add_argument("--model", default="gemini-3.5-flash-lite")
    parser.add_argument("--retries", type=int, default=2, help="Retries per stage after first attempt")
    parser.add_argument("--max-retry-wait", type=float, default=60)
    parser.add_argument("--timeout", type=float, default=90)
    parser.add_argument("--max-output-tokens", type=int, default=4096)
    parser.add_argument("--temperature", type=float, default=0.7)
    parser.add_argument("--budget-ledger", type=Path, default=Path("experiment_results_v2/request_budget.json"))
    parser.add_argument("--max-consecutive-service-errors", type=int, default=6)
    args = parser.parse_args(argv)
    if (args.repeats < 1 or args.max_calls < 0 or args.retries < 0 or args.max_output_tokens < 1 or args.max_consecutive_service_errors < 1
            or not math.isfinite(args.timeout) or args.timeout <= 0
            or not math.isfinite(args.max_retry_wait) or args.max_retry_wait < 0
            or not math.isfinite(args.temperature) or not 0 <= args.temperature <= 2
            or not re.fullmatch(r"[A-Za-z0-9._-]+", args.model)):
        parser.error("Invalid limits, temperature, or model")
    if args.execute and args.max_calls == 0:
        parser.error("--execute requires explicit positive --max-calls")
    benchmark = strict_json(args.benchmark.read_text())
    units = benchmark["units"]
    if len({unit["id"] for unit in units}) != len(units):
        parser.error("Duplicate unit IDs")
    if args.units:
        if set(args.units) - {u["id"] for u in units}:
            parser.error("Unknown --units IDs")
        units = [u for u in units if u["id"] in args.units]
    if not units:
        parser.error("Empty unit selection")
    config = {k: str(v) if isinstance(v, Path) else v for k, v in vars(args).items()}
    dependency, evaluator, schemas = None, None, {}
    try:
        evaluator = importlib.import_module("evaluate_v2")
        if not callable(getattr(evaluator, "evaluate_suite", None)):
            raise AttributeError("evaluate_suite missing")
        schemas = {unit["id"]: evaluator.test_schema(unit["id"]) for unit in units}
    except Exception as error:
        dependency = f"evaluate_v2.test_schema/evaluate_suite unavailable: {type(error).__name__}"
    directory = args.output or Path("experiment_results_v2") / datetime.now(timezone.utc).strftime("%Y%m%dT%H%M%S%fZ")
    directory.mkdir(parents=True, exist_ok=False)
    jobs = schedule(units, args.repeats, args.seed)
    sources = [Path(__file__), args.benchmark, Path(__file__).with_name("analyze_results_v2.py")]
    if evaluator and getattr(evaluator, "__file__", None):
        sources.append(Path(evaluator.__file__))
    sources.extend(Path("benchmark").glob("*v2*"))
    sources.extend(Path("benchmark/src").rglob("*.java"))
    sources.extend([Path("execute_tests_v2.py"), Path("mutation_v2.py"), Path("EXPERIMENT_PROTOCOL_V2.md"),
                    Path("benchmark/pom.xml")])
    hashes = {str(path): hashlib.sha256(path.read_bytes()).hexdigest() for path in sources if path.is_file()}
    root = Path(__file__).resolve().parent
    for path in sources:
        if not path.is_file():
            continue
        try:
            relative = path.resolve().relative_to(root)
        except ValueError:
            relative = Path("external_inputs") / (hashlib.sha256(path.read_bytes()).hexdigest()[:12] + "_" + path.name)
        target = directory / "source_snapshot" / relative
        target.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(path, target)
    prompts = {u["id"]: {c: prompt_for(u, c, schemas[u["id"]]) for c in CONDITIONS if c != "I"}
               for u in units if u["id"] in schemas}
    for unit in units:
        prompts.setdefault(unit["id"], {})["I_rules"] = prompt_for(unit, "rules", RULE_SCHEMA)
        if unit["id"] in schemas:
            prompts[unit["id"]]["I_tests_template"] = prompt_for(unit, "I", schemas[unit["id"]], "<stage1.rules>")
    manifest = {"version": 2, "created_utc": datetime.now(timezone.utc).isoformat(), "config": config,
                "gold_rule_totals": {u["id"]:len(u["gold_rules"]) for u in units if "gold_rules" in u},
                "unit_categories": {u["id"]:u.get("category") for u in units},
                "source_sha256": hashes, "schedule": jobs, "schemas": schemas, "prompts": prompts,
                "dependency": dependency, "nominal_calls_without_retries": len(units) * args.repeats * 5,
                "design": "Independent units; repeats nested within unit. Seed shuffles job order, not provider randomness.",
                "analysis_label": "exploratory", "status": "blocked" if dependency else "planned"}
    atomic_json(directory / "manifest.json", manifest)
    print(f'{directory}: {len(jobs)} jobs; nominal {manifest["nominal_calls_without_retries"]} calls; ceiling {args.max_calls}')
    if dependency:
        print(dependency)
        if args.execute:
            return 2
    if args.execute:
        key = KEY_PATH.read_text().strip()
        if not key:
            raise ValueError("Empty API key file")
        calls = run_jobs(directory, config, units, jobs, evaluator, schemas, key)
        statuses = {}
        for job in jobs:
            record = strict_json((directory / (job["job_id"] + ".json")).read_text())
            statuses[record["status"]] = statuses.get(record["status"], 0) + 1
        atomic_json(directory / "execution_status.json", {
            "finished_utc": datetime.now(timezone.utc).isoformat(), "request_reservations": calls,
            "planned_jobs": len(jobs), "job_statuses": statuses,
            "all_jobs_successful": statuses.get("ok", 0) == len(jobs)})
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
