"""Offline checks: python -m unittest -v test_evaluate_v2"""
import copy
import unittest

import evaluate_v2 as ev


def case(unit, inputs, expected, precondition=None):
    return {"id": "t", "requirement_id": unit, "rule_ids": [], "rule_basis": None,
            "inputs": inputs, "precondition": precondition or {}, "expected_outcome": expected}


def fixtures():
    units = list(ev.contracts["units"])
    cases = {u: [] for u in units}

    def add(n, inputs, expected, precondition=None):
        cases[units[n - 1]].append(case(units[n - 1], inputs, expected, precondition))

    for page, size, status in [(0, 20, 200), (-1, 20, 400), (0, 1, 200), (0, 0, 400),
                               (0, 100, 200), (0, 101, 400), (None, None, 200)]:
        add(1, dict(page=page, size=size), {"status": status})
    for birth, status in [(None, 400), ("2026-11-19", 200), ("2026-11-20", 400),
                          ("1996-11-19", 200), ("1995-11-19", 400)]:
        add(2, {"birthDate": birth}, {"status": status}, {"referenceDate": "2026-11-19"})
    for phone, status in [("", 400), ("123456789A", 400), ("1" * 9, 400),
                          ("1" * 10, 200), ("1" * 11, 200), ("1" * 12, 400)]:
        add(3, {"telephone": phone}, {"status": status})
    for score, dti, years, decision, rate in [
        (720, .35, 0, "APPROVED_TIER_1", 4.5), (650, .35, 2, "APPROVED_TIER_2", 6.5),
        (719, .36, 3, "MANUAL_REVIEW", 0), (649, .2, 5, "REJECTED", 0),
        (750, .46, 5, "REJECTED", 0), (700, .35, 1, "REJECTED", 0)]:
        add(4, dict(creditScore=score, debtToIncome=dti, employmentYears=years),
            dict(decision=decision, interestRate=rate))
    for tier, amount, coupon, discount, shipping in [
        ("GOLD", 50, None, 20, "FREE"), ("GOLD", 49, None, 15, "STANDARD"),
        ("SILVER", 75, None, 10, "FREE"), ("SILVER", 74, "SAVE5", 5, "STANDARD"),
        ("BRONZE", 100, None, 0, "FREE"), ("BRONZE", 99, None, 0, "STANDARD")]:
        add(5, dict(tier=tier, orderAmount=amount, couponCode=coupon),
            dict(discountPercentage=discount, shippingType=shipping))
    for age, hp, accidents, suspended, category, surcharge in [
        (20, 200, True, True, "DECLINED", 0), (24, 200, False, False, "HIGH", 50),
        (24, 199, False, False, "MODERATE", 20), (25, 200, True, False, "MODERATE", 25),
        (25, 200, False, False, "STANDARD", 0)]:
        add(6, dict(driverAge=age, horsepower=hp, hasAtFaultAccidents=accidents, licenseSuspended=suspended),
            dict(category=category, surchargePercent=surcharge))

    def states(n, events, states, errors=(), counters=None):
        expected = [dict(state=s, exception="IllegalStateException" if i in errors else None)
                    for i, s in enumerate(states)]
        if counters is not None:
            for row, counter in zip(expected, counters):
                row["failedAttempts"] = counter
        add(n, {"steps": events.split()}, expected)

    states(7, "FULFILL PAY FULFILL CANCEL", ["CREATED", "PAID", "FULFILLED", "FULFILLED"], (0, 3))
    states(7, "CANCEL", ["CANCELLED"])
    states(7, "PAY CANCEL", ["PAID", "REFUNDED"])
    states(8, "LOGIN_FAILURE LOGIN_SUCCESS LOGIN_FAILURE LOGIN_FAILURE LOGIN_FAILURE LOGIN_FAILURE ADMIN_UNLOCK REQUIRE_RESET RESET_SUCCESS",
           ["ACTIVE", "ACTIVE", "ACTIVE", "ACTIVE", "LOCKED_FAILED_LOGINS", "LOCKED_FAILED_LOGINS", "ACTIVE", "PASSWORD_RESET_REQUIRED", "ACTIVE"],
           (5,), [1, 0, 1, 2, 3, 3, 0, 0, 0])
    states(9, "UPGRADE PAYMENT_FAILS PAYMENT_RECOVERS USER_CANCEL REACTIVATE PAYMENT_FAILS GRACE_EXCEEDED",
           ["ACTIVE", "PAST_DUE", "ACTIVE", "CANCELED", "ACTIVE", "PAST_DUE", "EXPIRED"])
    states(9, "CYCLE_END", ["EXPIRED"])

    def atm(state="PIN_VERIFIED", attempts=0, balance=1000, limit=1000, status=None, dispensed=0, exception=None):
        return dict(state=state, pinAttempts=attempts, balance=balance, dailyLimitRemaining=limit,
                    status=status, dispensedAmount=dispensed, exception=exception)

    for amount, status in [(20, "SUCCESS"), (10, "INVALID_AMOUNT"), (500, "SUCCESS"),
                           (510, "INVALID_AMOUNT"), (25, "INVALID_AMOUNT")]:
        taken = amount if status == "SUCCESS" else 0
        add(10, {"steps": [{"action": "enterPin", "pin": "1234"}, {"action": "withdraw", "amount": amount}]},
            [atm(), atm(balance=1000-taken, limit=1000-taken, status=status, dispensed=taken)],
            dict(balance=1000, dailyLimitRemaining=1000, correctPin="1234"))
    add(10, {"steps": [{"action": "enterPin", "pin": "bad"}] * 3},
        [atm("INSERTED", 1), atm("INSERTED", 2), atm("PIN_BLOCKED", 3)],
        dict(balance=1000, dailyLimitRemaining=1000, correctPin="1234"))
    for balance, limit, status in [(10, 1000, "INSUFFICIENT_FUNDS"), (1000, 10, "DAILY_LIMIT_EXCEEDED")]:
        add(10, {"steps": [{"action": "enterPin", "pin": "1234"}, {"action": "withdraw", "amount": 20}]},
            [atm(balance=balance, limit=limit), atm(balance=balance, limit=limit, status=status)],
            dict(balance=balance, dailyLimitRemaining=limit, correctPin="1234"))
    for q, stock, status, state, price in [(1, 50, "SUCCESS", "AWAITING_PAYMENT", 1),
                                          (0, 50, "INVALID_QUANTITY", "CART", 0),
                                          (50, 50, "SUCCESS", "AWAITING_PAYMENT", 50),
                                          (51, 50, "INVALID_QUANTITY", "CART", 0),
                                          (2, 1, "OUT_OF_STOCK", "CART", 0)]:
        add(11, {"steps": [dict(action="preparePayment", quantity=q, unitPrice=1, isVipMember=False, couponCode=None)]},
            [dict(state=state, stock=stock, status=status, finalPrice=price)], dict(stock=stock))
    for success in (True, False):
        add(11, {"steps": [dict(action="preparePayment", quantity=2, unitPrice=50, isVipMember=True, couponCode="DISCOUNT10"),
                            dict(action="confirmPayment", quantity=2, paymentSuccess=success)]},
            [dict(state="AWAITING_PAYMENT", stock=10, status="SUCCESS", finalPrice=70),
             dict(state="COMPLETED" if success else "ABANDONED", stock=8 if success else 10,
                  status="SUCCESS" if success else "PAYMENT_REJECTED", finalPrice=0)], dict(stock=10))
    for q, status in [(1, "SUCCESS"), (0, "INVALID_SEAT_COUNT"), (9, "SUCCESS"), (10, "INVALID_SEAT_COUNT")]:
        valid = status == "SUCCESS"
        add(12, {"steps": [dict(action="book", seatsRequested=q, cabin="ECONOMY", isEliteMember=False, daysBeforeDeparture=0)]},
            [dict(state="CONFIRMED" if valid else "HOLD", availableSeats=10-q if valid else 10,
                  status=status, chargedPrice=q*200 if valid else 0)], dict(availableSeats=10))
    book = dict(action="book", seatsRequested=2, cabin="BUSINESS", isEliteMember=True, daysBeforeDeparture=14)
    booked = dict(state="CONFIRMED", availableSeats=8, status="SUCCESS", chargedPrice=840)
    add(12, {"steps": [book, {"action": "checkIn"}]},
        [booked, dict(state="CHECKED_IN", availableSeats=8, status="SUCCESS", chargedPrice=0)], dict(availableSeats=10))
    for days, status in [(7, "CANCELLED_WITH_REFUND"), (6, "CANCELLED_NO_REFUND")]:
        add(12, {"steps": [book, dict(action="cancel", seatsToReturn=2, daysBeforeDeparture=days)]},
            [booked, dict(state="CANCELLED", availableSeats=10, status=status, chargedPrice=0)], dict(availableSeats=10))
    for rows in cases.values():
        for i, row in enumerate(rows):
            row["id"] = f"t{i}"
    return cases


class EvaluatorTests(unittest.TestCase):
    def test_default_omission_is_not_explicit_page_boundary(self):
        row = case("R01_Pagination", {"page":None,"size":None}, {"status":200})
        result = ev.evaluate_suite("R01_Pagination", [row])
        self.assertEqual(result["covered_rule_ids"], ["G-R01-DEF"])

    def test_rejection_causes_must_be_isolated_for_rule_credit(self):
        row = case("R04_CreditApproval", {"creditScore":600,"debtToIncome":0.8,"employmentYears":2},
                   {"decision":"REJECTED","interestRate":0})
        result = ev.evaluate_suite("R04_CreditApproval", [row])
        self.assertEqual(result["valid_tests"],1)
        self.assertEqual(result["covered_rule_ids"],[])

    def setUp(self):
        self.cases = fixtures()

    def test_all_gold_rules_positive(self):
        for unit, rows in self.cases.items():
            with self.subTest(unit=unit):
                result = ev.evaluate_suite(unit, rows)
                self.assertEqual(result["valid_tests"], len(rows), result)
                self.assertEqual(result["coverage"], 1, result)

    def test_every_fixture_rejects_wrong_oracle(self):
        for unit, rows in self.cases.items():
            for row in rows:
                bad = copy.deepcopy(row)
                oracle = bad["expected_outcome"]
                snapshot = oracle[-1] if isinstance(oracle, list) else oracle
                field = next(iter(snapshot))
                snapshot[field] = "WRONG"
                with self.subTest(unit=unit, test=row["id"]):
                    result = ev.evaluate_suite(unit, [bad])
                    self.assertEqual(result["valid_tests"], 0)
                    self.assertEqual(result["covered_rule_ids"], [])

    def test_all_units_reject_empty_inputs_and_nonexistent_rule_ids(self):
        for unit, rows in self.cases.items():
            for field, value in [("inputs", {}), ("rule_ids", ["NONEXISTENT"]), ("expected_outcome", {})]:
                bad = copy.deepcopy(rows[0])
                bad[field] = value
                with self.subTest(unit=unit, field=field):
                    result = ev.evaluate_suite(unit, [bad])
                    self.assertEqual(result["valid_tests"], 0)
                    self.assertEqual(result["coverage"], 0)

    def test_no_text_or_claim_id_credit(self):
        unit = "R04_CreditApproval"
        row = self.cases[unit][0]
        row["rule_ids"] = ["G-R04-R4-LOWSCORE"]
        row["rule_basis"] = "REJECTED MANUAL_REVIEW G-R04-R3-MANUAL"
        result = ev.evaluate_suite(unit, [row])
        self.assertEqual(result["covered_rule_ids"], ["G-R04-R1-PRIME"])
        row["rule_ids"] = ["derived-1"]
        result = ev.evaluate_suite(unit, [row], [{"id": "derived-1", "description": "invented"}])
        self.assertEqual(result["covered_rule_ids"], ["G-R04-R1-PRIME"])
        self.assertEqual(ev.evaluate_suite(unit, [row], [])["valid_tests"], 0)

    def test_valid_but_wrong_oracles_fail_semantically(self):
        mutations = {
            "R01_Pagination": ("status", 400), "R02_PetAgeValidation": ("status", 200),
            "R03_PhoneValidation": ("status", 200), "R04_CreditApproval": ("interestRate", 6.5),
            "R05_DiscountShipping": ("discountPercentage", 0), "R06_InsurancePremium": ("category", "HIGH"),
            "R07_OrderLifecycle": ("state", "PAID"), "R08_AccountLockout": ("failedAttempts", 2),
            "R09_SubscriptionLifecycle": ("state", "ACTIVE"), "R10_ATMWithdrawal": ("balance", 1000),
            "R11_EcommerceCheckout": ("stock", 49), "R12_FlightReservation": ("availableSeats", 10),
        }
        for unit, (field, value) in mutations.items():
            row = copy.deepcopy(self.cases[unit][0])
            oracle = row["expected_outcome"]
            snapshot = oracle[-1] if isinstance(oracle, list) else oracle
            snapshot[field] = value
            with self.subTest(unit=unit):
                result = ev.evaluate_suite(unit, [row])
                self.assertEqual(result["valid_tests"], 0)
                self.assertIn("Wrong oracle", result["results"][0]["errors"][0])

    def test_ambiguous_domains_fail_closed(self):
        variants = [
            ("R02_PetAgeValidation", {"birthDate": "1996-11-18"}),
            ("R03_PhoneValidation", {"telephone": " 1234567890 "}),
            ("R04_CreditApproval", dict(creditScore=750, debtToIncome=.40, employmentYears=3)),
            ("R04_CreditApproval", dict(creditScore=700, debtToIncome=.355, employmentYears=3)),
            ("R05_DiscountShipping", dict(tier="SILVER", orderAmount=20, couponCode="save5")),
        ]
        for unit, inputs in variants:
            row = copy.deepcopy(self.cases[unit][0])
            row["inputs"] = inputs
            with self.subTest(unit=unit, inputs=inputs):
                self.assertEqual(ev.evaluate_suite(unit, [row])["valid_tests"], 0)
        row = copy.deepcopy(self.cases["R11_EcommerceCheckout"][-1])
        row["inputs"]["steps"][-1]["quantity"] = 3
        self.assertEqual(ev.evaluate_suite(row["requirement_id"], [row])["valid_tests"], 0)
        row = copy.deepcopy(self.cases["R12_FlightReservation"][-1])
        row["inputs"]["steps"][-1]["seatsToReturn"] = 3
        self.assertEqual(ev.evaluate_suite(row["requirement_id"], [row])["valid_tests"], 0)

    def test_replay_not_forged_initial_state(self):
        for unit in list(self.cases)[6:]:
            row = copy.deepcopy(self.cases[unit][0])
            row["precondition"]["state"] = "ACTIVE"
            self.assertEqual(ev.evaluate_suite(unit, [row])["valid_tests"], 0)
        unit = "R08_AccountLockout"
        row = case(unit, {"steps": ["LOGIN_FAILURE"]},
                   [dict(state="LOCKED_FAILED_LOGINS", failedAttempts=3, exception=None)])
        self.assertEqual(ev.evaluate_suite(unit, [row])["coverage"], 0)

    def test_priority_and_missing_preconditions_do_not_cover_boundaries(self):
        unit = "R10_ATMWithdrawal"
        row = case(unit, {"steps": [{"action": "withdraw", "amount": 20}]},
                   [dict(state="INSERTED", pinAttempts=0, balance=1000, dailyLimitRemaining=1000,
                         status="CARD_NOT_VERIFIED", dispensedAmount=0, exception=None)],
                   dict(balance=1000, dailyLimitRemaining=1000, correctPin="1234"))
        result = ev.evaluate_suite(unit, [row])
        self.assertEqual(result["valid_tests"], 1)
        self.assertEqual(result["coverage"], 0)
        unit = "R06_InsurancePremium"
        self.assertEqual(ev.evaluate_suite(unit, [self.cases[unit][0]])["covered_rule_ids"], ["G-R06-SUSPENDED"])
        unit = "R12_FlightReservation"
        row = copy.deepcopy(self.cases[unit][4])
        row["inputs"]["steps"][0]["seatsRequested"] = 1
        row["expected_outcome"][0].update(availableSeats=9, chargedPrice=420)
        row["expected_outcome"][1]["availableSeats"] = 9
        self.assertNotIn("G-R12-DTT-FARE-DISCOUNT", ev.evaluate_suite(unit, [row])["covered_rule_ids"])

    def test_strict_json_and_suite_interface(self):
        unit = "R01_Pagination"
        for value in (True, "0", float("nan"), float("inf"), 2**40):
            row = copy.deepcopy(self.cases[unit][0])
            row["inputs"]["page"] = value
            self.assertEqual(ev.evaluate_suite(unit, [row])["valid_tests"], 0)
        row = self.cases[unit][0]
        self.assertEqual(ev.evaluate_suite(unit, [row, row])["valid_tests"], 0)
        self.assertEqual(ev.evaluate_suite(unit, [None])["valid_tests"], 0)
        self.assertTrue(ev.evaluate_suite(unit, [])["suite_errors"])
        for rules in ({}, [{"id": "x"}, {"id": "x"}], [{"id": ""}]):
            with self.assertRaises(ValueError):
                ev.evaluate_suite(unit, [row], rules)
        with self.assertRaises(ValueError):
            ev.evaluate_suite("unknown", [])
        with self.assertRaises(ValueError):
            ev.evaluate_suite(unit, {"tests": [row]})
        schema = ev.test_schema(unit)
        schema["properties"].clear()
        self.assertIn("tests", ev.test_schema(unit)["properties"])


if __name__ == "__main__":
    unittest.main()
