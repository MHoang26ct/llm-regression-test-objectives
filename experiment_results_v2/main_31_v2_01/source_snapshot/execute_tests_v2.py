#!/usr/bin/env python3
"""Execute structured tests against real Java subjects, without input repair or LLM calls.

CLI: python3 execute_tests_v2.py suites.json --output execution.json
Input: {"suites": [{"unit_id": "R01_Pagination", "condition": "C1", "tests":
         [{"id": "t1", "input": {"page": 0, "size": 20},
           "expected": {"page": 0, "size": 20}}]}]}

bridge_schema(unit_id) describes executable inputs and observable oracle fields.
Expected is a nonempty subset of observed fields, compared without coercion; floats
use rel_tol=abs_tol=1e-9. Null expected values are literal, not wildcards. Exceptions
are subject outcomes, not process failures. Input/type errors never invoke Java.
STT uses initialState/events (strings or null); R08 also requires initialFailedAttempts.
R08 initial states are reached through public events, not private-field injection.
Hybrids use constructor arguments plus events [{"method": ..., Java arguments...}].
No prose aliases, relative dates, implicit login/PIN/payment, or enum correction.
Each test gets a fresh JVM. No coverage or mutation measurement is implied.
"""

import argparse
import base64
import datetime
import hashlib
import json
import math
import os
from pathlib import Path
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parent
BENCHMARK = ROOT / "benchmark"
BRIDGE = "org.research.testdesign.bridge.StructuredTestBridge"

# Field descriptors: Java-compatible wire types, not business-domain constraints.
# Out-of-domain values remain executable tests of subject validation.
FIELDS = {
    "R01_Pagination": {"page": "int?", "size": "int?"},
    "R02_PetAgeValidation": {"birthDate": "date?", "referenceDate": "date"},
    "R03_PhoneValidation": {"phoneNumber": "str?"},
    "R04_CreditApproval": {"creditScore": "int", "debtToIncomeRatio": "float", "employmentYears": "int"},
    "R05_DiscountShipping": {"tier": "GOLD|SILVER|BRONZE?", "orderAmount": "float", "couponCode": "str?"},
    "R06_InsurancePremium": {"driverAge": "int", "horsepower": "int", "hasAtFaultAccidents": "bool", "licenseSuspended": "bool"},
    "R07_OrderLifecycle": {"initialState": "CREATED|PAID|FULFILLED|CANCELLED|REFUNDED", "events": "events"},
    "R08_AccountLockout": {"initialState": "ACTIVE|LOCKED_FAILED_LOGINS|PASSWORD_RESET_REQUIRED|SUSPENDED", "initialFailedAttempts": "int", "events": "events"},
    "R09_SubscriptionLifecycle": {"initialState": "TRIAL|ACTIVE|PAST_DUE|CANCELED|EXPIRED", "events": "events"},
    "R10_ATMWithdrawal": {"initialBalance": "float", "dailyLimit": "float", "events": "events"},
    "R11_EcommerceCheckout": {"initialStock": "int", "events": "events"},
    "R12_FlightReservation": {"initialAvailableSeats": "int", "events": "events"},
}
METHODS = {
    "R01_Pagination": "resolvePagination", "R02_PetAgeValidation": "validateBirthDate",
    "R03_PhoneValidation": "validatePhoneNumber", "R04_CreditApproval": "evaluate",
    "R05_DiscountShipping": "calculatePricing", "R06_InsurancePremium": "assessRisk",
}
EVENTS = {
    "R07_OrderLifecycle": "PAY|CANCEL|FULFILL?",
    "R08_AccountLockout": "LOGIN_SUCCESS|LOGIN_FAILURE|REQUIRE_RESET|RESET_SUCCESS|ADMIN_UNLOCK|ADMIN_SUSPEND?",
    "R09_SubscriptionLifecycle": "UPGRADE|PAYMENT_FAILS|PAYMENT_RECOVERS|USER_CANCEL|REACTIVATE|GRACE_EXCEEDED|CYCLE_END?",
    "R10_ATMWithdrawal": {
        "enterPin": {"enteredPin": "str?", "correctPin": "str?"},
        "requestWithdrawal": {"amount": "float"}, "ejectCard": {},
    },
    "R11_EcommerceCheckout": {
        "preparePayment": {"quantity": "int", "unitPrice": "float", "isVipMember": "bool", "couponCode": "str?"},
        "confirmPayment": {"paymentSuccess": "bool", "quantity": "int"},
    },
    "R12_FlightReservation": {
        "book": {"seatsRequested": "int", "cabin": "ECONOMY|BUSINESS|FIRST?", "isEliteMember": "bool", "daysBeforeDeparture": "int"},
        "checkIn": {}, "cancel": {"daysBeforeDeparture": "int", "seatsToReturn": "int"},
    },
}
OBSERVABLES = {
    "R01_Pagination": {"page": "int", "size": "int"},
    "R02_PetAgeValidation": {},
    "R03_PhoneValidation": {},
    "R04_CreditApproval": {"decision": "APPROVED_TIER_1|APPROVED_TIER_2|MANUAL_REVIEW|REJECTED", "interestRate": "float", "reason": "str"},
    "R05_DiscountShipping": {"discountPercentage": "float", "shippingType": "FREE|STANDARD", "ruleApplied": "str"},
    "R06_InsurancePremium": {"category": "STANDARD|MODERATE|HIGH|DECLINED", "surchargePercent": "float", "rationale": "str"},
    "R07_OrderLifecycle": {"currentState": "CREATED|PAID|FULFILLED|CANCELLED|REFUNDED"},
    "R08_AccountLockout": {"currentState": "ACTIVE|LOCKED_FAILED_LOGINS|PASSWORD_RESET_REQUIRED|SUSPENDED", "consecutiveFailedAttempts": "int"},
    "R09_SubscriptionLifecycle": {"currentState": "TRIAL|ACTIVE|PAST_DUE|CANCELED|EXPIRED"},
    "R10_ATMWithdrawal": {"status": "SUCCESS|INSUFFICIENT_FUNDS|DAILY_LIMIT_EXCEEDED|INVALID_AMOUNT|CARD_NOT_VERIFIED", "dispensedAmount": "float", "remainingBalance": "float", "cardState": "INSERTED|PIN_VERIFIED|PIN_BLOCKED|EJECTED", "pinAttempts": "int", "balance": "float"},
    "R11_EcommerceCheckout": {"status": "SUCCESS|OUT_OF_STOCK|INVALID_QUANTITY|INVALID_STATE|PAYMENT_REJECTED", "finalPrice": "float", "state": "CART|AWAITING_PAYMENT|COMPLETED|ABANDONED", "stock": "int"},
    "R12_FlightReservation": {"outcome": "SUCCESS|FLIGHT_FULL|INVALID_SEAT_COUNT|INVALID_STATUS|CANCELLED_WITH_REFUND|CANCELLED_NO_REFUND", "chargedPrice": "float", "status": "HOLD|CONFIRMED|CHECKED_IN|CANCELLED", "availableSeats": "int"},
}


def bridge_schema(unit_id):
    """Return strict bridge contract; independent of semantic coverage evaluator."""
    if unit_id not in FIELDS:
        raise ValueError(f"unknown unit_id: {unit_id}")
    return {"input": FIELDS[unit_id], "events": EVENTS.get(unit_id),
            "expected": {"exception": "str?", **OBSERVABLES[unit_id]},
            "expected_policy": "nonempty subset; exception defaults to null"}


def _value(value, descriptor, path):
    nullable = descriptor.endswith("?")
    kind = descriptor.removesuffix("?")
    if value is None and nullable:
        return
    valid = False
    if kind == "int":
        valid = type(value) is int and -(2**31) <= value < 2**31
    elif kind == "float":
        try:
            valid = type(value) in (int, float) and math.isfinite(value)
        except OverflowError:
            valid = False
    elif kind == "bool":
        valid = type(value) is bool
    elif kind == "str":
        valid = type(value) is str
    elif kind == "date":
        if type(value) is str:
            try:
                valid = datetime.date.fromisoformat(value).isoformat() == value
            except ValueError:
                pass
    elif "|" in kind:
        valid = type(value) is str and value in kind.split("|")
    if not valid:
        raise ValueError(f"{path}: expected {descriptor}")


def _fields(value, fields, path):
    if type(value) is not dict:
        raise ValueError(f"{path}: expected object")
    missing, unknown = set(fields) - value.keys(), value.keys() - set(fields)
    if missing or unknown:
        raise ValueError(f"{path}: missing={sorted(missing)}, unknown={sorted(unknown)}")
    for name, descriptor in fields.items():
        if descriptor != "events":
            _value(value[name], descriptor, f"{path}.{name}")


def _line(method, values):
    def token(value):
        if value is None:
            return "~"
        text = str(value).lower() if type(value) is bool else str(value)
        return base64.b64encode(text.encode("utf-8")).decode("ascii")
    return "\t".join([method, *(token(v) for v in values)])


def _plan(unit_id, inputs):
    bridge_schema(unit_id)
    _fields(inputs, FIELDS[unit_id], "input")
    setup = []
    if unit_id in METHODS:
        return [unit_id, "new", _line(METHODS[unit_id], (inputs[name] for name in FIELDS[unit_id]))], 0
    events = inputs["events"]
    if type(events) is not list or not events or len(events) > 1000:
        raise ValueError("input.events: expected 1..1000 events")
    if unit_id in ("R07_OrderLifecycle", "R09_SubscriptionLifecycle"):
        constructor = _line("new", [inputs["initialState"]])
    elif unit_id == "R08_AccountLockout":
        constructor = "new"
        state, attempts = inputs["initialState"], inputs["initialFailedAttempts"]
        if state == "LOCKED_FAILED_LOGINS":
            if attempts != 3:
                raise ValueError("locked initial state requires initialFailedAttempts=3")
            setup = ["LOGIN_FAILURE"] * 3
        else:
            if not 0 <= attempts <= 2:
                raise ValueError("initialFailedAttempts must be 0..2 outside locked state")
            setup = ["LOGIN_FAILURE"] * attempts
            if state != "ACTIVE":
                setup.append({"PASSWORD_RESET_REQUIRED": "REQUIRE_RESET", "SUSPENDED": "ADMIN_SUSPEND"}[state])
        setup = [_line("handleEvent", [event]) for event in setup]
    else:
        constructor = _line("new", [inputs[k] for k in FIELDS[unit_id] if k != "events"])
    calls = []
    for index, event in enumerate(events):
        specification = EVENTS[unit_id]
        if type(specification) is str:
            _value(event, specification, f"input.events[{index}]")
            calls.append(_line("handleEvent", [event]))
        else:
            if type(event) is not dict or type(event.get("method")) is not str or event["method"] not in specification:
                raise ValueError(f"input.events[{index}]: unknown/missing method")
            method = event["method"]
            _fields(event, {"method": "str", **specification[method]}, f"input.events[{index}]")
            calls.append(_line(method, [event[k] for k in specification[method]]))
    return [unit_id, constructor, *setup, *calls], len(setup)


def _expected(unit_id, expected):
    if type(expected) is not dict or not expected:
        raise ValueError("expected: nonempty object required")
    fields = {"exception": "str?", **OBSERVABLES[unit_id]}
    for name, value in expected.items():
        if name not in fields:
            raise ValueError(f"expected: unknown field {name}")
        _value(value, fields[name], f"expected.{name}")
    # A successful state/value assertion cannot pass on an unexpected exception.
    return {"exception": None, **expected}


def _matches(expected, actual):
    if type(expected) in (int, float) and type(actual) in (int, float):
        return math.isclose(expected, actual, rel_tol=1e-9, abs_tol=1e-9)
    return type(expected) is type(actual) and expected == actual


def build_bridge(timeout=120):
    """Compile using existing Maven test dependencies; no pom or subject changes."""
    process = subprocess.run(["mvn", "-q", "-DskipTests", "test-compile"], cwd=BENCHMARK,
                             capture_output=True, text=True, timeout=timeout)
    if process.returncode:
        raise RuntimeError(f"Maven compilation failed ({process.returncode}):\n{process.stdout}\n{process.stderr}")


def execute_suite(unit_id, tests, condition=None, *, compile_java=True, timeout=10):
    """Return per-test validity/execution/oracle results; never infer missing inputs.

    compile_java=False only after build_bridge() in same run. Semantic requirement
    coverage remains evaluate_v2.evaluate_suite's job; this function measures Java
    conformance to supplied expected values, not requirement-oracle correctness.
    """
    bridge_schema(unit_id)
    if type(tests) is not list:
        raise ValueError("tests must be a list")
    rows, plans = [], []
    for index, test in enumerate(tests):
        row = {"index": index, "id": test.get("id", index) if type(test) is dict else index,
               "input_valid": False, "oracle_valid": False, "executed": False,
               "oracle_match": None}
        rows.append(row)
        try:
            if type(test) is not dict:
                raise ValueError("test must be an object")
            # Metadata used by generation/evaluation is retained but never executable.
            allowed = {"id", "input", "expected", "technique", "techniques", "rationale", "description", "name", "covers", "rule_ids"}
            if test.keys() - allowed:
                raise ValueError(f"test: unknown fields {sorted(test.keys() - allowed)}")
            if "input" not in test:
                raise ValueError("test: missing input")
            plan, setup_count = _plan(unit_id, test["input"])
            row["input_valid"] = True
            expected = _expected(unit_id, test.get("expected"))
            row["oracle_valid"] = True
            plans.append((row, plan, setup_count, expected))
        except (ValueError, UnicodeError) as error:
            row["validation_error"] = str(error)
    build_error = None
    if plans and compile_java:
        try:
            build_bridge()
        except (OSError, RuntimeError, subprocess.TimeoutExpired) as error:
            build_error = str(error)
    classpath = os.pathsep.join(str(BENCHMARK / "target" / p) for p in ("test-classes", "classes"))
    for row, plan, setup_count, expected in plans:
        if build_error:
            row["execution_error"] = build_error
            continue
        try:
            process = subprocess.run(["java", "-cp", classpath, BRIDGE], input="\n".join(plan) + "\n",
                                     capture_output=True, text=True, timeout=timeout)
            if process.returncode:
                raise RuntimeError(f"Java bridge exited {process.returncode}: {process.stderr.strip()}")
            payload = json.loads(process.stdout)
            trace = payload["trace"]
            if any("exception" in step for step in trace[:setup_count]) or len(trace) <= setup_count:
                raise RuntimeError("initial-state setup failed; test not executed")
            trace = trace[setup_count:]
            last = trace[-1]
            actual = {"exception": last.get("exception"), **last["snapshot"]}
            if type(last.get("result")) is dict:
                actual.update(last["result"])
            row.update(executed=True, actual=actual, trace=trace,
                       oracle_match=all(k in actual and _matches(v, actual[k]) for k, v in expected.items()))
            row["mismatches"] = {k: {"expected": v, "actual": actual.get(k), "present": k in actual}
                                  for k, v in expected.items() if k not in actual or not _matches(v, actual[k])}
        except (OSError, RuntimeError, subprocess.TimeoutExpired, ValueError, KeyError, TypeError) as error:
            row["execution_error"] = str(error)
    count = len(rows)
    valid = sum(r["input_valid"] and r["oracle_valid"] for r in rows)
    executed = sum(r["executed"] for r in rows)
    passed = sum(r["oracle_match"] is True for r in rows)
    source_files = sorted((BENCHMARK / "src/main/java").rglob("*.java"))
    digest = hashlib.sha256()
    for path in source_files:
        digest.update(str(path.relative_to(BENCHMARK)).encode())
        digest.update(path.read_bytes())
    return {"unit_id": unit_id, "condition": condition, "total": count, "valid": valid,
            "executed": executed, "oracle_matches": passed, "oracle_mismatches": executed - passed,
            "validity_rate": valid / count if count else None,
            "execution_rate": executed / valid if valid else None,
            "oracle_match_rate": passed / executed if executed else None,
            "subject_source_sha256": digest.hexdigest(), "mutation_testing": "not_run",
            "results": rows}


def generated_plan(unit_id, test):
    """Lossless adapter from the evaluator wire schema to fixed Java calls.

    Field renames and constructor states are protocol mappings, never inferred
    inputs. All stateful tests start at the public constructor state.
    """
    from evaluate_v2 import test_schema, _validate
    _validate(test, test_schema(unit_id)["properties"]["tests"]["items"])
    x, p = test["inputs"], test["precondition"]
    n = int(unit_id[1:3])
    if n <= 6:
        args = {1: lambda: [x["page"], x["size"]],
                2: lambda: [x["birthDate"], p["referenceDate"]],
                3: lambda: [x["telephone"]],
                4: lambda: [x["creditScore"], x["debtToIncome"], x["employmentYears"]],
                5: lambda: [x["tier"], x["orderAmount"], x["couponCode"]],
                6: lambda: [x[k] for k in ("driverAge", "horsepower", "hasAtFaultAccidents", "licenseSuspended")]}[n]()
        return [unit_id, "new", _line(METHODS[unit_id], args)]
    if n <= 9:
        constructor = {7: _line("new", ["CREATED"]), 8: "new", 9: _line("new", ["TRIAL"])}[n]
        return [unit_id, constructor, *[_line("handleEvent", [e]) for e in x["steps"]]]
    constructors = {10: lambda: [p["balance"], p["dailyLimitRemaining"]],
                    11: lambda: [p["stock"]], 12: lambda: [p["availableSeats"]]}
    calls = []
    for s in x["steps"]:
        action = s["action"]
        if n == 10:
            method, args = {"enterPin": lambda: ("enterPin", [s["pin"], p["correctPin"]]),
                            "withdraw": lambda: ("requestWithdrawal", [s["amount"]]),
                            "eject": lambda: ("ejectCard", [])}[action]()
        else:
            keys = {"preparePayment": ("quantity", "unitPrice", "isVipMember", "couponCode"),
                    "confirmPayment": ("paymentSuccess", "quantity"),
                    "book": ("seatsRequested", "cabin", "isEliteMember", "daysBeforeDeparture"),
                    "checkIn": (), "cancel": ("daysBeforeDeparture", "seatsToReturn")}[action]
            method, args = action, [s[k] for k in keys]
        calls.append(_line(method, args))
    return [unit_id, _line("new", constructors[n]()), *calls]


def generated_actual(unit_id, trace):
    """Map observed Java values, not the model oracle, to contract snapshots."""
    n = int(unit_id[1:3])
    if n <= 3:
        error = trace[0].get("exception")
        if error not in (None, "IllegalArgumentException"):
            raise ValueError("Unexpected subject exception: " + error)
        return {"status": 400 if error else 200}
    if n <= 6:
        if trace[0].get("exception"):
            raise ValueError("Unexpected subject exception")
        keys = {4: ("decision", "interestRate"), 5: ("discountPercentage", "shippingType"),
                6: ("category", "surchargePercent")}[n]
        return {k: trace[0]["result"][k] for k in keys}
    output = []
    for step in trace:
        snap, result = step["snapshot"], step.get("result")
        if n <= 9:
            row = {"state": snap["currentState"], "exception": step.get("exception")}
            if n == 8:
                row["failedAttempts"] = snap["consecutiveFailedAttempts"]
        elif n == 10:
            row = {"state": snap["cardState"], "pinAttempts": snap["pinAttempts"],
                   "balance": snap["balance"], "dailyLimitRemaining": snap["dailyLimitRemaining"],
                   "exception": step.get("exception"), "status": None, "dispensedAmount": 0}
            if isinstance(result, dict):
                row.update(status=result["status"], dispensedAmount=result["dispensedAmount"])
        else:
            if step.get("exception"):
                raise ValueError("Unexpected subject exception")
            row = {"state": snap["state" if n == 11 else "status"],
                   **{k: result[k] for k in (("status", "finalPrice") if n == 11 else ("outcome", "chargedPrice"))},
                   **{k: snap[k] for k in (("stock",) if n == 11 else ("availableSeats",))}}
            if n == 12:
                row["status"] = row.pop("outcome")
        output.append(row)
    return output


def execute_generated_suite(unit_id, tests, compile_java=True, timeout=10):
    """Execute exact v2 tests, including wrong oracles, without rewriting them."""
    from evaluate_v2 import _same
    if compile_java:
        build_bridge()
    cp = os.pathsep.join(str(BENCHMARK / "target" / p) for p in ("test-classes", "classes"))
    rows = []
    for index, test in enumerate(tests):
        row = {"index": index, "executed": False, "oracle_match": None}
        try:
            plan = generated_plan(unit_id, test)
            process = subprocess.run(["java", "-cp", cp, BRIDGE], input="\n".join(plan) + "\n",
                                     capture_output=True, text=True, timeout=timeout)
            if process.returncode:
                raise RuntimeError(process.stderr.strip())
            trace = json.loads(process.stdout)["trace"]
            actual = generated_actual(unit_id, trace)
            row.update(executed=True, actual=actual, trace=trace,
                       oracle_match=_same(actual, test["expected_outcome"]))
        except (OSError, RuntimeError, ValueError, KeyError, TypeError, subprocess.TimeoutExpired) as error:
            row["error"] = str(error)
        rows.append(row)
    return {"unit_id": unit_id, "total": len(rows), "executed": sum(r["executed"] for r in rows),
            "oracle_matches": sum(r["oracle_match"] is True for r in rows), "results": rows,
            "mutation_testing": "not_run"}


def _load_json(path):
    def unique(pairs):
        result = {}
        for key, value in pairs:
            if key in result:
                raise ValueError(f"duplicate JSON key: {key}")
            result[key] = value
        return result
    def nonfinite(value):
        raise ValueError(f"invalid JSON number: {value}")
    return json.loads(path.read_text(), object_pairs_hook=unique, parse_constant=nonfinite)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("input", type=Path, nargs="?")
    parser.add_argument("--output", type=Path)
    parser.add_argument("--schema", choices=FIELDS)
    parser.add_argument("--run", type=Path, help="Execute parsed v2 jobs from an experiment run")
    args = parser.parse_args()
    if args.schema:
        print(json.dumps(bridge_schema(args.schema), indent=2))
        return
    if args.run:
        from run_experiment_v2 import atomic_json, strict_json
        if args.output is None or args.output.exists():
            parser.error('--run requires a new --output JSON path')
        manifest = strict_json((args.run/'manifest.json').read_text())
        build_bridge()
        suites = []
        for job in manifest['schedule']:
            path = args.run/(job['job_id']+'.json')
            data = strict_json(path.read_text()) if path.exists() else {'status':'not_run'}
            if data['status'] != 'ok':
                suites.append(dict(job, generation_status=data['status'], execution=None))
                continue
            result = execute_generated_suite(job['unit'],data['parsed']['tests'],compile_java=False)
            suites.append(dict(job,generation_status='ok',execution=result))
        source_hashes = {str(p):hashlib.sha256(p.read_bytes()).hexdigest()
                         for p in sorted((BENCHMARK/'src').rglob('*.java'))}
        args.output.parent.mkdir(parents=True,exist_ok=True)
        atomic_json(args.output,{'schema_version':'v2-generated-execution',
                                'source_sha256':source_hashes,'suites':suites})
        print(f'Executed {sum(s["execution"] is not None for s in suites)} generated suites; failures remain explicit.')
        return
    if args.input is None:
        parser.error("input required unless --schema is used")
    document = _load_json(args.input)
    _fields(document, {"suites": "events"}, "document")
    if type(document["suites"]) is not list:
        raise ValueError("suites must be an array")
    suites = document["suites"]
    for suite in suites:
        _fields(suite, {"unit_id": "str", "condition": "str", "tests": "events"}, "suite")
        bridge_schema(suite["unit_id"])
        if type(suite["tests"]) is not list:
            raise ValueError("suite.tests must be an array")
    # Compile once; no handwritten benchmark tests are run as condition suites.
    build_bridge()
    output = {"schema_version": "execution-v2", "suites": [
        execute_suite(s["unit_id"], s["tests"], s["condition"], compile_java=False) for s in suites]}
    text = json.dumps(output, indent=2, allow_nan=False) + "\n"
    if args.output:
        args.output.parent.mkdir(parents=True, exist_ok=True)
        with tempfile.NamedTemporaryFile(mode="w", dir=args.output.parent, delete=False) as handle:
            temporary = Path(handle.name)
            handle.write(text)
        try:
            temporary.replace(args.output)
        finally:
            temporary.unlink(missing_ok=True)
    else:
        print(text, end="")


if __name__ == "__main__":
    main()
