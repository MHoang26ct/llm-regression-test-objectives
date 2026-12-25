"""Integration tests require Maven and Java; no network model calls."""
import copy
import unittest
from test_evaluate_v2 import fixtures
from execute_tests_v2 import build_bridge, execute_generated_suite


class JavaIntegrationTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        build_bridge()

    def test_all_contract_fixtures_execute_without_repair(self):
        for unit, tests in fixtures().items():
            with self.subTest(unit=unit):
                result = execute_generated_suite(unit, tests, compile_java=False)
                self.assertEqual(result["executed"], len(tests), result)
                self.assertEqual(result["oracle_matches"], len(tests), result)

    def test_empty_input_is_not_repaired(self):
        test = copy.deepcopy(fixtures()["R01_Pagination"][0])
        test["inputs"] = {}
        result = execute_generated_suite("R01_Pagination", [test], compile_java=False)
        self.assertEqual(result["executed"], 0)

    def test_wrong_oracle_still_executes_and_fails(self):
        test = copy.deepcopy(fixtures()["R01_Pagination"][0])
        test["expected_outcome"]["status"] = 400
        original = copy.deepcopy(test)
        result = execute_generated_suite("R01_Pagination", [test], compile_java=False)
        self.assertEqual(result["executed"], 1)
        self.assertEqual(result["oracle_matches"], 0)
        self.assertEqual(test, original)


if __name__ == "__main__":
    unittest.main()
