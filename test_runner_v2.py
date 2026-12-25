"""Offline checks only: python3 test_runner_v2.py. No API key or network used."""
import json
import tempfile
import unittest
from pathlib import Path
from types import SimpleNamespace
from unittest.mock import patch

import analyze_results_v2 as analysis
import run_experiment_v2 as runner

SCHEMA = {"type": "object", "required": ["tests"], "additionalProperties": False,
          "properties": {"tests": {"type": "array", "items": {"type": "object"}}}}
CONFIG = {"max_calls": 2, "retries": 3, "max_retry_wait": 5}
UNIT = {"id": "R01_Pagination", "requirement_text": "Accept page >= 0.", "applicable_techniques": ["BVA", "EP"]}


def response(payload):
    return {"http_status": 200, "body": json.dumps({"candidates": [{"content": {"parts": [{"text": json.dumps(payload)}]}}],
                                                   "usageMetadata": {"totalTokenCount": 10}})}


class OfflineTests(unittest.TestCase):
    def test_permanent_configuration_error_stops_remaining_jobs(self):
        with tempfile.TemporaryDirectory() as temp:
            instance = runner.Runner(temp,dict(CONFIG,max_calls=10),"",
                                     lambda *a:{"http_status":404,"body":"retired model"},lambda _:None)
            self.assertEqual(instance.call("j1","tests","p",SCHEMA)["status"],"http_error")
            self.assertEqual(instance.call("j2","tests","p",SCHEMA)["status"],"configuration_circuit_open")
            self.assertEqual(instance.calls,1)

    def test_circuit_breaker_stops_further_service_requests(self):
        with tempfile.TemporaryDirectory() as temp:
            instance = runner.Runner(temp,dict(CONFIG,max_calls=10,max_consecutive_service_errors=2),"",
                                     lambda *a:{"http_status":503,"body":"unavailable"},lambda _:None)
            self.assertEqual(instance.call("j1","tests","p",SCHEMA)["status"],"http_error")
            self.assertEqual(instance.call("j2","tests","p",SCHEMA)["status"],"service_circuit_open")
            self.assertEqual(instance.calls,2)

    def test_nonfinite_exponent_is_rejected_before_logging_parsed_value(self):
        with self.assertRaises(ValueError):
            runner.strict_json('{"x":1e999}')

    def test_global_budget_cannot_cross_400(self):
        with tempfile.TemporaryDirectory() as temp:
            path = Path(temp)/"budget.json"
            path.write_text(json.dumps({"authorized_limit":400,"reserved":399}))
            self.assertTrue(runner.reserve_global_request(path))
            self.assertFalse(runner.reserve_global_request(path))
            self.assertEqual(json.loads(path.read_text())["reserved"],400)

    def test_primary_coverage_does_not_depend_on_trace_ids(self):
        import evaluate_v2 as ev
        from test_evaluate_v2 import fixtures
        tests = fixtures()["R01_Pagination"]
        tests[0]["rule_ids"] = ["not-a-derived-rule"]
        result = runner.assess_payload(ev, "R01_Pagination", {"tests":tests}, [{"id":"r1"}])
        self.assertEqual(result["metrics"]["validated_rule_coverage"]["numerator"],7)
        self.assertEqual(result["metrics"]["strict_artifact_validity"]["numerator"],6)

    def test_budget_retry_and_log_preservation(self):
        with tempfile.TemporaryDirectory() as temp:
            calls, sleeps = [], []
            def send(*args):
                calls.append(1)
                if len(calls) == 2:
                    saved = json.loads((Path(temp) / "attempt-000001.json").read_text())
                    self.assertEqual(saved["status"], "http_error")
                    self.assertIn("[REDACTED]", saved["response"]["body"])
                return {"http_status": 429, "body": "secret-key", "retry_after": "1"}
            def sleep(delay):
                self.assertTrue((Path(temp) / "attempt-000001.json").exists())
                sleeps.append(delay)
            instance = runner.Runner(temp, CONFIG, "secret-key", send, sleep)
            result = instance.call("j", "tests", "prompt", SCHEMA)
            self.assertEqual(result["status"], "http_error")
            self.assertIsNone(result["quality"])
            self.assertEqual(len(calls), 2)
            self.assertEqual(sleeps, [1])
            self.assertEqual(instance.call("k", "tests", "p", SCHEMA)["status"], "budget_exhausted")
            self.assertEqual(len(list(Path(temp).glob("attempt-*.json"))), 2)
            self.assertNotIn("secret-key", "".join(p.read_text() for p in Path(temp).glob("*.json")))

    def test_retry_after_exceeding_bound_does_not_retry_early(self):
        with tempfile.TemporaryDirectory() as temp:
            instance = runner.Runner(temp, CONFIG, "", lambda *a: {"http_status": 503, "body": "", "retry_after": "600"},
                                     lambda _: self.fail("must not sleep"))
            instance.call("j", "tests", "p", SCHEMA)
            self.assertEqual(instance.calls, 1)

    def test_malformed_schema_and_valid_are_distinct_no_repair(self):
        cases = [(response({"tests": []}), "ok"), (response({"wrong": []}), "schema_error"),
                 ({"http_status": 200, "body": "```json\n{}\n```"}, "malformed_json"),
                 ({"http_status": 401, "body": "denied"}, "http_error")]
        for reply, expected in cases:
            with self.subTest(expected=expected), tempfile.TemporaryDirectory() as temp:
                instance = runner.Runner(temp, CONFIG, "", lambda *a: reply)
                result = instance.call("j", "tests", "p", SCHEMA)
                self.assertEqual(result["status"], expected)
                self.assertEqual(instance.calls, 1)
                log = json.loads((Path(temp) / "attempt-000001.json").read_text())
                self.assertEqual(log["response"], reply)

    def test_evaluator_exception_is_missing_not_zero(self):
        with tempfile.TemporaryDirectory() as temp:
            instance = runner.Runner(temp, CONFIG, "", lambda *a: response({"tests": []}))
            def fail(_):
                raise ValueError("bad")
            result = instance.call("j", "tests", "p", SCHEMA, fail)
            self.assertEqual(result["status"], "evaluation_error")
            self.assertIsNone(result["quality"])

    def test_staged_budget_and_independent_schedule(self):
        self.assertEqual(runner.schedule([UNIT], 2, 3), runner.schedule([UNIT], 2, 3))
        self.assertEqual(len(runner.schedule([UNIT], 2, 3)), 8)
        with tempfile.TemporaryDirectory() as temp:
            jobs = [{"unit": UNIT["id"], "repeat": 1, "condition": "I", "job_id": "job-000001"}]
            calls = runner.run_jobs(temp, dict(CONFIG, max_calls=1), [UNIT], jobs, SimpleNamespace(),
                                    {UNIT["id"]: SCHEMA}, "", lambda *a: response({"rules": [{
                                        "id": "r1", "technique": "BVA", "description": "boundary",
                                        "expected_outcome": "ok", "evidence": UNIT["requirement_text"]}]}))
            result = json.loads((Path(temp) / "job-000001.json").read_text())
            self.assertEqual(calls, 1)
            self.assertEqual(result["status"], "budget_exhausted")
            self.assertIsNone(result["quality"])
            self.assertEqual(result["stage1"]["status"], "ok")

    def test_exact_paired_unit_analysis_and_missingness(self):
        with tempfile.TemporaryDirectory() as temp:
            jobs = []
            for unit, repeat, condition, n, d in [("u1", 1, "B0", 1, 3), ("u1", 1, "I", 2, 3),
                                                 ("u1", 2, "B0", 0, 3), ("u1", 2, "I", None, None),
                                                 ("u2", 1, "B0", 0, 3), ("u2", 1, "I", 1, 1)]:
                job = {"job_id": f"job-{len(jobs)}", "unit": unit, "repeat": repeat, "condition": condition}
                jobs.append(job)
                quality = {"coverage": {"numerator": n, "denominator": d}} if n is not None else None
                runner.atomic_json(Path(temp) / (job["job_id"] + ".json"),
                                   dict(job, status="ok" if quality else "http_error", quality=quality))
            runner.atomic_json(Path(temp) / "manifest.json", {"schedule": jobs})
            report = analysis.summarize(temp)
            contrast = next(row for row in report["paired_differences"] if row["contrast"] == "I minus B0")
            self.assertEqual(contrast["paired_units"], 2)
            self.assertEqual(contrast["mean_unit_difference"]["numerator"], 2)
            self.assertEqual(contrast["mean_unit_difference"]["denominator"], 3)
            self.assertIsNone(report["raw_observations"][3]["quality"])
            self.assertIsNone(report["costs"][0]["observed_token_totals"]["totalTokenCount"])

    def test_dry_run_no_transport_or_key(self):
        with tempfile.TemporaryDirectory() as temp:
            benchmark = Path(temp) / "benchmark.json"
            runner.atomic_json(benchmark, {"units": [UNIT]})
            evaluator = SimpleNamespace(test_schema=lambda _: SCHEMA, evaluate_suite=lambda *a, **k: {})
            output = Path(temp) / "plan"
            with patch.object(runner.importlib, "import_module", return_value=evaluator), \
                 patch.object(runner, "transport", side_effect=AssertionError("network forbidden")), \
                 patch.object(runner, "KEY_PATH", Path(temp) / "missing-key"):
                self.assertEqual(runner.main(["--benchmark", str(benchmark), "--output", str(output)]), 0)
            manifest = json.loads((output / "manifest.json").read_text())
            self.assertFalse(manifest["config"]["execute"])
            self.assertEqual(len(manifest["schedule"]), 12)
            self.assertEqual(list(output.glob("attempt-*.json")), [])
            self.assertIn("I_tests_template", manifest["prompts"][UNIT["id"]])

    def test_strict_json_and_schema(self):
        for text in ('{"x":1,"x":2}', '{"x":NaN}'):
            with self.assertRaises(ValueError):
                runner.strict_json(text)
        with self.assertRaises(ValueError):
            runner.validate(True, {"enum": [1]})
        with self.assertRaises(ValueError):
            runner.validate("2025-02-30", {"type": "string", "format": "date"})
        with self.assertRaises(RuntimeError):
            runner.validate({}, {"$ref": "unknown"})


if __name__ == "__main__":
    unittest.main()
