"""MTD-12 v2: deterministic, requirement-grounded test-design evaluation.

No API/Java calls. This is oracle/coverage validation, NOT execution coverage.
See contracts_v2.json limitations: disagreements fail closed, never earn credit.
Test steps replay constructor state; each expected snapshot must match. One wrong
step invalidates the whole test (no partial coverage). Exceptions preserve state
and subsequent steps run as if the test caught the declared exception.

Public API:
  contracts / CONTRACTS: loaded contract document, treat as read-only.
  test_schema(unit_id): standalone JSON Schema for {"tests": [test, ...]}.
  evaluate_suite(unit_id, tests, rules=None): tests is a list (not wrapper).
    rules=None permits references to this unit's gold IDs; otherwise a list of
    unique {"id": nonempty string, ...} defines allowed traceability IDs only.
    Rule prose/IDs NEVER determine semantic coverage. Empty rule_ids allowed.
    Unknown units or malformed rule catalogs raise ValueError. Invalid individual
    tests yield diagnostics and zero credit. Empty suites yield suite_errors.
"""

import copy
import json
import math
import re
from datetime import date, timedelta
from pathlib import Path

_ROOT = Path(__file__).resolve().parent / "benchmark"
CONTRACTS = json.loads((_ROOT / "contracts_v2.json").read_text())
contracts = CONTRACTS
_UNITS = {u["id"]: u for u in json.loads((_ROOT / "benchmark_specs.json").read_text())["units"]}


def _unit(unit_id):
    if unit_id not in CONTRACTS["units"] or unit_id not in _UNITS:
        raise ValueError(f"Unknown unit: {unit_id}")
    return CONTRACTS["units"][unit_id]


def interface_notes(unit_id):
    """Public adapter semantics, not gold rules. Same information for every arm.

    These conventions narrow the synthetic benchmark; they are not claims about
    an external REST deployment or unspecified production behavior.
    """
    _unit(unit_id)
    common = ("Use concrete values, not prose placeholders. Empty precondition is {}. "
              "All required expected fields describe observable values, not explanatory text. ")
    notes = {
        1: "A null page or size means that query parameter is omitted. Status is a requirement-level adapter, not a live HTTP request.",
        2: "Choose an explicit precondition.referenceDate representing today; birthDate is a date or null. Avoid dates strictly between the 30th and 31st anniversaries and leap-day anniversary ambiguity. Status maps accepted/rejected to 200/400.",
        3: "telephone is a string or null. Use ASCII digits for numeric strings. Surrounding whitespace on a nonblank phone is outside the supported unambiguous domain. Status maps accepted/rejected to 200/400.",
        4: "interestRate is expressed in percentage points (4.5, not 0.045); it is 0 for MANUAL_REVIEW and REJECTED. To avoid a known spec-implementation disagreement, do not use DTI strictly between 0.35 and 0.36 or creditScore>=720 with DTI in (0.35,0.45].",
        5: "discountPercentage is percentage points (20, not 0.20). Recognized coupons are case-sensitive in this supported domain; avoid case variants of SAVE5.",
        6: "surchargePercent is percentage points; DECLINED has surchargePercent 0. Rule priority follows the listed order.",
        7: "Each test constructs a fresh order in CREATED. inputs.steps lists events in order. expected_outcome contains a snapshot after EVERY event. Catch a declared IllegalStateException and continue with unchanged state; exception is null on success.",
        8: "Each test constructs a fresh ACTIVE account with failedAttempts 0. List every event and one snapshot after each event. exception is null on success; rejected events use IllegalStateException and preserve state/counter. Use only transitions specified by the requirement and locked login rejection.",
        9: "Each test starts in TRIAL and lists every event and one snapshot after each. exception is null on specified transitions; illegal events preserve state and use IllegalStateException. EXPIRED+UPGRADE is outside the supported domain.",
        10: "Each test starts with INSERTED card and pinAttempts 0, balance/dailyLimitRemaining/correctPin from explicit precondition. One snapshot per step. For PIN/eject events status is null and dispensedAmount is 0; withdrawal uses a status and dispensedAmount (0 on rejection). exception is null unless an illegal PIN event throws IllegalStateException, preserving state. Withdrawal validation priority is card verification, amount validity, funds, then daily limit. eject sets EJECTED. Both balances are observable.",
        11: "Each test constructs CART with precondition.stock. List every step and snapshot. Invalid quantity/stock/state returns corresponding schema status with finalPrice 0, preserving state/stock. Successful preparation returns discounted finalPrice, moves to AWAITING_PAYMENT, and does not deduct stock. Confirmation returns finalPrice 0 and SUCCESS or PAYMENT_REJECTED. Confirmation quantity must equal prepared quantity. Coupon DISCOUNT10 is case-sensitive in the supported domain. Discounts add. Avoid negative stock/prices.",
        12: "Each test starts HOLD with precondition.availableSeats. One snapshot per step. Failed booking has chargedPrice 0 and preserves state/inventory. Successful booking returns total discounted fare. checkIn/cancel return chargedPrice 0. Invalid transitions return INVALID_STATUS. Discounts add. Only cancel a CONFIRMED booking and return its actual seat count; cancellation from HOLD is outside the supported domain. Fare-discount coverage is a specific rubric subset, not all possible pricing behavior."
    }
    return common + notes[int(unit_id[1:3])]


def _inline(schema):
    if isinstance(schema, list):
        return [_inline(s) for s in schema]
    if isinstance(schema, dict):
        if "$ref" in schema:
            return _inline(CONTRACTS["$defs"][schema["$ref"].split("/")[-1]])
        result = {k: _inline(v) for k, v in schema.items()}
        # Explicit types avoid provider-dependent inference for nullable enums.
        if "type" not in result and ("enum" in result or "const" in result):
            values = result.get("enum", [result.get("const")])
            kinds = {"null" if v is None else "boolean" if type(v) is bool else
                     "string" if isinstance(v, str) else "number" for v in values}
            result["type"] = sorted(kinds) if len(kinds) > 1 else next(iter(kinds))
        return result
    return schema


def test_schema(unit_id):
    """Return fresh standalone schema; numeric limits match supported domain."""
    unit = _unit(unit_id)
    properties = {
        "id": {"type": "string", "minLength": 1},
        "requirement_id": {"const": unit_id},
        "rule_ids": {"type": "array", "uniqueItems": True,
                     "items": {"type": "string", "minLength": 1}},
        "rule_basis": {"type": ["string", "null"]},
        **unit,
    }
    item = {"type": "object", "properties": properties,
            "required": list(properties), "additionalProperties": False}
    return _inline({"type": "object", "properties": {
        "tests": {"type": "array", "minItems": 1, "items": item}},
        "required": ["tests"], "additionalProperties": False})


def _same(a, b):
    # bool must never compare equal to integer (Python True == 1).
    if type(a) in (int, float) and type(b) in (int, float):
        return math.isclose(a, b, rel_tol=1e-12, abs_tol=1e-8)
    if type(a) is not type(b):
        return False
    if isinstance(a, dict):
        return a.keys() == b.keys() and all(_same(a[k], b[k]) for k in a)
    if isinstance(a, list):
        return len(a) == len(b) and all(_same(x, y) for x, y in zip(a, b))
    return a == b


def _validate(value, schema, path="test"):
    """Validate only JSON Schema keywords emitted by test_schema; no dependency."""
    if "oneOf" in schema:
        matches = 0
        for branch in schema["oneOf"]:
            try:
                _validate(value, branch, path)
                matches += 1
            except ValueError:
                pass
        if matches != 1:
            raise ValueError(f"{path}: must match exactly one action schema")
        return
    kinds = schema.get("type", [])
    kinds = [kinds] if isinstance(kinds, str) else kinds
    types = {"object": dict, "array": list, "string": str, "integer": int,
             "boolean": bool, "null": type(None)}
    if kinds and not any((type(value) in (int, float) if k == "number"
                          else type(value) is types[k]) for k in kinds):
        raise ValueError(f"{path}: wrong type")
    if "const" in schema and not _same(value, schema["const"]):
        raise ValueError(f"{path}: wrong constant")
    if "enum" in schema and not any(type(value) is type(v) and value == v
                                   or type(value) in (int, float) and type(v) in (int, float) and value == v
                                   for v in schema["enum"]):
        raise ValueError(f"{path}: unsupported value")
    if type(value) in (int, float):
        if not math.isfinite(value) or value < schema.get("minimum", -math.inf) or value > schema.get("maximum", math.inf):
            raise ValueError(f"{path}: number outside finite domain")
    if isinstance(value, str):
        if len(value) < schema.get("minLength", 0):
            raise ValueError(f"{path}: empty string")
        if schema.get("format") == "date":
            if not re.fullmatch(r"[0-9]{4}-[0-9]{2}-[0-9]{2}", value):
                raise ValueError(f"{path}: date must be YYYY-MM-DD")
            date.fromisoformat(value)
    if isinstance(value, dict):
        props = schema.get("properties", {})
        if set(schema.get("required", [])) - value.keys():
            raise ValueError(f"{path}: missing required fields")
        if schema.get("additionalProperties") is False and value.keys() - props.keys():
            raise ValueError(f"{path}: unknown fields")
        for key, val in value.items():
            if key in props:
                _validate(val, props[key], f"{path}.{key}")
    if isinstance(value, list):
        if len(value) < schema.get("minItems", 0):
            raise ValueError(f"{path}: empty list")
        if schema.get("uniqueItems") and len({json.dumps(v, sort_keys=True) for v in value}) != len(value):
            raise ValueError(f"{path}: duplicate entries")
        for index, val in enumerate(value):
            _validate(val, schema.get("items", {}), f"{path}[{index}]")


def _coupon(value, canonical):
    if value is not None and value.upper() == canonical and value != canonical:
        raise ValueError("Ambiguous coupon case: Java/prose differ")
    return value == canonical


def _stateless(n, x, p):
    hits = []
    if n == 1:
        page, size = x["page"], x["size"]
        a, b = 0 if page is None else page, 20 if size is None else size
        status = 200 if a >= 0 and 1 <= b <= 100 else 400
        # Atomic boundary evidence isolates other dimensions to valid values.
        hits = [r for ok, r in [
            (page == 0 and 1 <= b <= 100, "P-MIN"),
            (a == -1 and 1 <= b <= 100, "P-LOW"),
            (a >= 0 and b == 1, "S-MIN"), (a >= 0 and b == 0, "S-LOW"),
            (a >= 0 and b == 100, "S-MAX"), (a >= 0 and b == 101, "S-HIGH"),
            (page is None and size is None, "DEF")] if ok]
        return {"status": status}, hits
    if n == 2:
        today = date.fromisoformat(p["referenceDate"])
        birth = date.fromisoformat(x["birthDate"]) if x["birthDate"] is not None else None
        if birth is None:
            return {"status": 400}, ["NULL"]
        years = today.year - birth.year - ((today.month, today.day) < (birth.month, birth.day))
        exact30 = today.year - birth.year == 30 and (today.month, today.day) == (birth.month, birth.day)
        if years == 30 and not exact30:
            raise ValueError("Ambiguous age between 30th and 31st anniversaries")
        status = 400 if birth > today or years > 30 else 200
        if birth == today:
            hits.append("TODAY")
        if birth - today == timedelta(days=1):
            hits.append("FUT")
        if exact30:
            hits.append("MAX30")
        if today.year - birth.year == 31 and (today.month, today.day) == (birth.month, birth.day):
            hits.append("OVER30")
        return {"status": status}, hits
    if n == 3:
        phone = x["telephone"]
        if phone and phone.strip() and phone != phone.strip():
            raise ValueError("Ambiguous phone whitespace: Java/prose differ")
        digits = phone is not None and re.fullmatch(r"[0-9]+", phone) is not None
        status = 200 if digits and 10 <= len(phone) <= 11 else 400
        if phone is None or not phone.strip():
            hits.append("BLANK")
        elif not digits:
            hits.append("NONNUM")
        if digits and len(phone) in (9, 10, 11, 12):
            hits.append(f"LEN{len(phone)}")
        return {"status": status}, hits
    if n == 4:
        s, d, e = x["creditScore"], x["debtToIncome"], x["employmentYears"]
        decision, rate = "REJECTED", 0
        if s >= 720 and d <= .35:
            decision, rate = "APPROVED_TIER_1", 4.5
            hits.append("R1-PRIME")
        elif 650 <= s <= 719 and d <= .35 and e >= 2:
            decision, rate = "APPROVED_TIER_2", 6.5
            hits.append("R2-STD")
        elif 650 <= s <= 719 and .36 <= d <= .45 and e >= 3:
            decision = "MANUAL_REVIEW"
            hits.append("R3-MANUAL")
        if s < 650 and d <= .45:
            hits.append("R4-LOWSCORE")
        if d > .45 and s >= 650:
            hits.append("R5-HIGHDTI")
        if 650 <= s <= 719 and d <= .35 and e < 2:
            hits.append("R6-LOWEMP")
        java_manual = s >= 650 and .35 < d <= .45 and e >= 3
        if java_manual and decision != "MANUAL_REVIEW":
            raise ValueError("Conflicting credit decision: Java/prose differ")
        return {"decision": decision, "interestRate": rate}, hits
    if n == 5:
        tier, amount = x["tier"], x["orderAmount"]
        coupon = _coupon(x["couponCode"], "SAVE5")
        if tier == "GOLD":
            discount, shipping, rule = (20, "FREE", "R1-GOLD-HIGH") if amount >= 50 else (15, "STANDARD", "R2-GOLD-LOW")
        elif tier == "SILVER" and amount >= 75:
            discount, shipping, rule = 10, "FREE", "R3-SILVER-HIGH"
        elif tier == "SILVER" and coupon:
            discount, shipping, rule = 5, "STANDARD", "R4-SILVER-COUPON"
        elif tier == "BRONZE" and amount >= 100:
            discount, shipping, rule = 0, "FREE", "R5-BRONZE-HIGH"
        else:
            discount, shipping, rule = 0, "STANDARD", "R6-DEFAULT"
        return {"discountPercentage": discount, "shippingType": shipping}, [rule]
    if n == 6:
        if x["licenseSuspended"]:
            category, surcharge, rule = "DECLINED", 0, "SUSPENDED"
        elif x["driverAge"] < 25:
            category, surcharge, rule = ("HIGH", 50, "YOUNG-FAST") if x["horsepower"] >= 200 else ("MODERATE", 20, "YOUNG-STD")
        elif x["hasAtFaultAccidents"]:
            category, surcharge, rule = "MODERATE", 25, "ADULT-ACC"
        else:
            category, surcharge, rule = "STANDARD", 0, "ADULT-CLEAN"
        return {"category": category, "surchargePercent": surcharge}, [rule]
    raise ValueError("Unsupported stateless unit")


_ORDER = {("CREATED", "PAY"): "PAID", ("CREATED", "CANCEL"): "CANCELLED",
          ("PAID", "FULFILL"): "FULFILLED", ("PAID", "CANCEL"): "REFUNDED"}
_SUB = {("TRIAL", "UPGRADE"): "ACTIVE", ("TRIAL", "CYCLE_END"): "EXPIRED",
        ("ACTIVE", "PAYMENT_FAILS"): "PAST_DUE", ("ACTIVE", "USER_CANCEL"): "CANCELED",
        ("PAST_DUE", "PAYMENT_RECOVERS"): "ACTIVE", ("PAST_DUE", "GRACE_EXCEEDED"): "EXPIRED",
        ("CANCELED", "REACTIVATE"): "ACTIVE", ("CANCELED", "CYCLE_END"): "EXPIRED"}


def _states(n, steps, unit_id):
    state = {7: "CREATED", 8: "ACTIVE", 9: "TRIAL"}[n]
    counter, outputs, hits = 0, [], []
    for event in steps:
        before, exception = state, None
        if n in (7, 9):
            if n == 9 and (state, event) == ("EXPIRED", "UPGRADE"):
                raise ValueError("Unspecified EXPIRED + UPGRADE transition")
            target = (_ORDER if n == 7 else _SUB).get((state, event))
            if target is None:
                exception = "IllegalStateException"
            else:
                state = target
            for rule in _UNITS[unit_id]["gold_rules"]:
                if (before, event) == (rule["from"], rule["event"]) and (
                    exception == rule["expected"] or exception is None and state == rule.get("to")
                ):
                    hits.append(rule["id"])
        else:
            rule = None
            if state == "ACTIVE":
                if event == "LOGIN_SUCCESS":
                    counter, rule = 0, "T1-SUCCESS"
                elif event == "LOGIN_FAILURE":
                    counter += 1
                    if counter == 3:
                        state, rule = "LOCKED_FAILED_LOGINS", "T3-LOCK3"
                    else:
                        rule = "T2-FAIL12"
                elif event == "REQUIRE_RESET":
                    state, rule = "PASSWORD_RESET_REQUIRED", "T5-RESET"
                elif event == "ADMIN_SUSPEND":
                    state = "SUSPENDED"
                else:
                    exception = "IllegalStateException"
            elif state == "LOCKED_FAILED_LOGINS" and event == "ADMIN_UNLOCK":
                state, counter, rule = "ACTIVE", 0, "T4-UNLOCK"
            elif state == "PASSWORD_RESET_REQUIRED" and event == "RESET_SUCCESS":
                state, counter, rule = "ACTIVE", 0, "T6-RESETSUCC"
            elif state == "PASSWORD_RESET_REQUIRED" and event == "ADMIN_SUSPEND":
                state = "SUSPENDED"
            else:
                exception = "IllegalStateException"
                if state == "LOCKED_FAILED_LOGINS" and event == "LOGIN_FAILURE":
                    rule = "INV-LOCKED-LOGIN"
            if rule:
                hits.append("G-R08-" + rule)
        output = {"state": state, "exception": exception}
        if n == 8:
            output["failedAttempts"] = counter
        outputs.append(output)
    return outputs, hits


def _atm(steps, p):
    state, attempts = "INSERTED", 0
    balance, limit = p["balance"], p["dailyLimitRemaining"]
    outputs, hits = [], []
    for step in steps:
        status, exception, dispensed = None, None, 0
        if step["action"] == "enterPin":
            if state != "INSERTED":
                exception = "IllegalStateException"
            elif step["pin"] == p["correctPin"]:
                state, attempts = "PIN_VERIFIED", 0
                hits.append("STT-PIN-SUCC")
            else:
                attempts += 1
                if attempts == 3:
                    state = "PIN_BLOCKED"
                    hits.append("STT-PIN-BLOCK")
        elif step["action"] == "eject":
            state = "EJECTED"
        else:
            amount = step["amount"]
            if state != "PIN_VERIFIED":
                status = "CARD_NOT_VERIFIED"
            elif amount < 20 or amount > 500 or amount % 10 != 0:
                status = "INVALID_AMOUNT"
            elif amount > balance:
                status = "INSUFFICIENT_FUNDS"
                hits.append("DTT-FUNDS")
            elif amount > limit:
                status = "DAILY_LIMIT_EXCEEDED"
                hits.append("DTT-LIMIT")
            else:
                status, dispensed = "SUCCESS", amount
                balance -= amount
                limit -= amount
            for value, expected, suffix in [(20, "SUCCESS", "MIN"), (10, "INVALID_AMOUNT", "BELOW-MIN"),
                                            (500, "SUCCESS", "MAX"), (510, "INVALID_AMOUNT", "ABOVE-MAX"),
                                            (25, "INVALID_AMOUNT", "MULTIPLE")]:
                if amount == value and status == expected:
                    hits.append("BVA-" + suffix)
        outputs.append(dict(state=state, pinAttempts=attempts, balance=balance,
                            dailyLimitRemaining=limit, status=status,
                            dispensedAmount=dispensed, exception=exception))
    return outputs, hits


def _checkout(steps, p):
    state, stock, prepared = "CART", p["stock"], None
    outputs, hits = [], []
    for step in steps:
        price = 0
        q = step["quantity"]
        if step["action"] == "preparePayment":
            coupon = _coupon(step["couponCode"], "DISCOUNT10")
            if state != "CART":
                status = "INVALID_STATE"
            elif q < 1 or q > 50:
                status = "INVALID_QUANTITY"
            elif q > stock:
                status = "OUT_OF_STOCK"
                hits.append("DTT-STOCK")
            else:
                subtotal = q * step["unitPrice"]
                discount = (.15 if step["isVipMember"] else 0) + (.10 if coupon else 0) + (.05 if subtotal >= 100 else 0)
                price = max(0, subtotal * (1 - discount))
                status, state, prepared = "SUCCESS", "AWAITING_PAYMENT", q
                if step["isVipMember"] and coupon and subtotal >= 100:
                    hits.append("DTT-DISCOUNT-COMBO")
            for value, expected, suffix in [(1, "SUCCESS", "QMIN"), (0, "INVALID_QUANTITY", "QZERO"),
                                            (50, "SUCCESS", "QMAX"), (51, "INVALID_QUANTITY", "QOVER")]:
                if q == value and status == expected:
                    hits.append("BVA-" + suffix)
        elif state != "AWAITING_PAYMENT":
            status = "INVALID_STATE"
        else:
            if q != prepared:
                raise ValueError("Ambiguous payment quantity differs from prepared quantity")
            if step["paymentSuccess"]:
                stock -= q
                status, state = "SUCCESS", "COMPLETED"
                hits.append("STT-PAY-OK")
            else:
                status, state = "PAYMENT_REJECTED", "ABANDONED"
                hits.append("STT-PAY-FAIL")
        outputs.append(dict(state=state, stock=stock, status=status, finalPrice=price))
    return outputs, hits


def _flight(steps, p):
    state, seats, booked = "HOLD", p["availableSeats"], None
    outputs, hits = [], []
    for step in steps:
        price = 0
        action = step["action"]
        if action == "book":
            q = step["seatsRequested"]
            if state != "HOLD":
                status = "INVALID_STATUS"
            elif q < 1 or q > 9:
                status = "INVALID_SEAT_COUNT"
            elif q > seats:
                status = "FLIGHT_FULL"
            else:
                discount = (.20 if step["isEliteMember"] else 0) + (.10 if step["daysBeforeDeparture"] >= 14 else 0)
                price = q * {"ECONOMY": 200, "BUSINESS": 600, "FIRST": 1200}[step["cabin"]] * (1 - discount)
                seats -= q
                status, state, booked = "SUCCESS", "CONFIRMED", q
                if q == 2 and step["cabin"] == "BUSINESS" and step["isEliteMember"] and step["daysBeforeDeparture"] >= 14:
                    hits.append("DTT-FARE-DISCOUNT")
            for value, expected in [(1, "SUCCESS"), (0, "INVALID_SEAT_COUNT"), (9, "SUCCESS"), (10, "INVALID_SEAT_COUNT")]:
                if q == value and status == expected:
                    hits.append(f"BVA-SEAT{value}")
        elif action == "checkIn":
            if state == "CONFIRMED":
                status, state = "SUCCESS", "CHECKED_IN"
                hits.append("STT-CONFIRM-CHECKIN")
            else:
                status = "INVALID_STATUS"
        elif state == "HOLD":
            raise ValueError("Ambiguous HOLD cancellation creates inventory")
        elif state != "CONFIRMED":
            status = "INVALID_STATUS"
        else:
            if step["seatsToReturn"] != booked:
                raise ValueError("Ambiguous seatsToReturn differs from booked seats")
            seats += booked
            state = "CANCELLED"
            refund = step["daysBeforeDeparture"] >= 7
            status = "CANCELLED_WITH_REFUND" if refund else "CANCELLED_NO_REFUND"
            hits.append("DTT-REFUND-YES" if refund else "DTT-REFUND-NO")
        outputs.append(dict(state=state, availableSeats=seats, status=status, chargedPrice=price))
    return outputs, hits


def _oracle(unit_id, x, p):
    n = int(unit_id[1:3])
    if n <= 6:
        outcome, hits = _stateless(n, x, p)
    elif n <= 9:
        return _states(n, x["steps"], unit_id)
    else:
        outcome, hits = {10: _atm, 11: _checkout, 12: _flight}[n](x["steps"], p)
    return outcome, [f"G-R{n:02d}-" + h for h in hits]


def evaluate_suite(unit_id, tests, rules=None):
    """Return JSON-safe diagnostics and coverage fraction in [0,1].

    Keys: unit_id, total_tests, valid_tests, invalid_tests, total_gold_rules,
    covered_rule_ids, uncovered_rule_ids, coverage, suite_errors, results.
    Each result: index, id, valid, errors, covered_rule_ids. Valid means schema,
    traceability references, supported semantics and complete oracle all agree.
    Does not assert that free-text derived rules are true or supported.
    """
    schema = test_schema(unit_id)["properties"]["tests"]["items"]
    gold = {r["id"] for r in _UNITS[unit_id]["gold_rules"]}
    allowed = gold
    if rules is not None:
        if not isinstance(rules, list) or any(not isinstance(r, dict) or not isinstance(r.get("id"), str) or not r["id"].strip() for r in rules):
            raise ValueError("rules must be a list of objects with nonempty id")
        allowed = {r["id"] for r in rules}
        if len(allowed) != len(rules):
            raise ValueError("Duplicate rule IDs")
    if not isinstance(tests, list):
        raise ValueError("tests must be a list, not response wrapper")
    results, covered, seen = [], set(), set()
    # Duplicate IDs invalidate every occurrence, not merely the later occurrence.
    ids = [t.get("id") for t in tests if isinstance(t, dict) and isinstance(t.get("id"), str)]
    duplicate_ids = {i for i in ids if i in seen or seen.add(i)}
    for index, test in enumerate(tests):
        result = {"index": index, "id": test.get("id") if isinstance(test, dict) else None,
                  "valid": False, "errors": [], "covered_rule_ids": []}
        phase = "schema"
        try:
            _validate(test, schema)
            if test["id"] in duplicate_ids:
                raise ValueError("Duplicate test ID")
            phase = "traceability"
            if set(test["rule_ids"]) - allowed:
                raise ValueError("Unknown rule IDs: " + ", ".join(sorted(set(test["rule_ids"]) - allowed)))
            phase = "unsupported_oracle_domain"
            outcome, hits = _oracle(unit_id, test["inputs"], test["precondition"])
            phase = "wrong_oracle"
            if not _same(test["expected_outcome"], outcome):
                raise ValueError("Wrong oracle: expected_outcome differs from deterministic model")
            if set(hits) - gold:
                raise RuntimeError("Evaluator predicate references nonexistent gold rule")
            result["valid"] = True
            result["covered_rule_ids"] = sorted(set(hits))
            covered.update(hits)
        except (ValueError, OverflowError) as error:
            result["error_kind"] = phase
            result["errors"].append(str(error))
        results.append(result)
    valid = sum(r["valid"] for r in results)
    return {"unit_id": unit_id, "total_tests": len(tests), "valid_tests": valid,
            "invalid_tests": len(tests) - valid, "total_gold_rules": len(gold),
            "covered_rule_ids": sorted(covered), "uncovered_rule_ids": sorted(gold - covered),
            "coverage": len(covered) / len(gold),
            "suite_errors": [] if tests else ["Empty suite"], "results": results}
