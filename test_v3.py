"""Meaningful endpoint/structure/scheduling tests; no network or provider calls."""
import copy
import unittest

from evaluate_v3 import classify, result_from_stdout
from run_experiment_v3 import create_schedule, validate_plan, sanitize_java_context


def run(failure=None, count=1, **kwargs):
    failures = [] if failure is None else [dict(test='edge(example.GeneratedRegressionTest)',
        exception=failure, message='expected:<1> but was:<2>')]
    return dict(returncode=0, timeout=False,
                junit=dict(run_count=count, failure_count=len(failures), failures=failures), **kwargs)


class EndpointTests(unittest.TestCase):
    def test_positive_requires_fixed_pass_and_buggy_failure(self):
        self.assertEqual(classify([run()]*3, [run('java.lang.AssertionError')]*3), 'candidate_detection')

    def test_fixed_failing_is_never_detection(self):
        self.assertEqual(classify([run('java.lang.AssertionError')]*3,
                                  [run('java.lang.AssertionError')]*3), 'fixed_failing')

    def test_intermittent_fixed_failure_is_flaky(self):
        self.assertEqual(classify([run(), run('java.lang.AssertionError'), run()], [run()]*3), 'flaky')

    def test_intermittent_buggy_failure_is_flaky(self):
        self.assertEqual(classify([run()]*3, [run(), run('java.lang.AssertionError'), run()]), 'flaky')

    def test_no_detection_is_valid_negative(self):
        self.assertEqual(classify([run()]*3, [run()]*3), 'stable_no_detection')

    def test_transfer_errors_never_count_as_detection(self):
        for kind in ['java.lang.NoSuchMethodError', 'java.lang.NoClassDefFoundError',
                     'java.lang.ExceptionInInitializerError', 'java.lang.SecurityException']:
            with self.subTest(kind=kind):
                self.assertEqual(classify([run()]*3, [run(kind)]*3), 'transfer_or_environment_failure')

    def test_timeout_does_not_count_as_detection(self):
        bad = run('java.lang.AssertionError')
        bad['timeout'] = True
        self.assertEqual(classify([run()]*3, [bad]*3), 'runtime_timeout')

    def test_zero_tests_is_not_a_passing_suite(self):
        self.assertEqual(classify([run(count=0)]*3, [run(count=0)]*3), 'empty_suite')

    def test_changing_executed_test_count_is_flaky(self):
        self.assertEqual(classify([run(), run(count=2), run()], [run()]*3), 'flaky')

    def test_runtime_crash_is_not_assertion_detection(self):
        bad = run()
        bad.update(returncode=1, junit=None)
        self.assertEqual(classify([run()]*3, [bad]*3), 'runtime_environment_failure')

    def test_duplicate_result_markers_are_rejected(self):
        s = 'V3_RESULT={"run_count":1,"failure_count":0,"failures":[]}'
        self.assertIsNotNone(result_from_stdout(s))
        self.assertIsNone(result_from_stdout(s + '\n' + s))
        self.assertIsNone(result_from_stdout('V3_RESULT={"run_count":1,"failure_count":1,"failures":[]}'))


class PlanTests(unittest.TestCase):
    def test_context_removes_tracker_and_repair_comments_without_changing_literals(self):
        source = '''/* license */
package example;
// Fix for LANG-123 START
class C {
    String url = "https://example.com//keep";
    String text = "/* literal */";
    char slash = '/'; /* See MATH-456 */
}
'''
        actual = sanitize_java_context(source)
        self.assertNotIn('LANG-123', actual)
        self.assertNotIn('MATH-456', actual)
        self.assertNotIn('START', actual)
        self.assertIn('"https://example.com//keep"', actual)
        self.assertIn('"/* literal */"', actual)
        self.assertIn("char slash = '/';", actual)
        self.assertEqual(sanitize_java_context(actual), actual)

    def test_rejects_duplicate_empty_and_illformed_rules(self):
        rule = dict(id='R1', goal='boundary', inputs='zero', oracle='true')
        valid = {'rules': [rule]}
        self.assertEqual(validate_plan(valid), valid)
        invalid = [{'rules': []}, {'rules': [rule, rule]},
                   {'rules': [dict(rule, id='arbitrary')]}, {'rules': [dict(rule, oracle='')]},
                   {'rules': [dict(rule, oracle=None)]}, {'rules': [dict(rule, extra='x')]}]
        for value in invalid:
            with self.subTest(value=value):
                with self.assertRaises(ValueError):
                    validate_plan(value)

    def test_schedule_keeps_pairs_and_every_scheduled_job(self):
        manifest = {'cases': [{'case': 'Lang-17'}, {'case': 'Math-1'}]}
        jobs = create_schedule(manifest, 2)
        self.assertEqual(len(jobs), 8)
        self.assertEqual(len({j['job_id'] for j in jobs}), 8)
        self.assertEqual(jobs, create_schedule(copy.deepcopy(manifest), 2))
        for i in range(0, len(jobs), 2):
            self.assertEqual(jobs[i]['case'], jobs[i+1]['case'])
            self.assertEqual(jobs[i]['repetition'], jobs[i+1]['repetition'])
            self.assertEqual({jobs[i]['condition'], jobs[i+1]['condition']}, {'B2', 'I'})


if __name__ == '__main__':
    unittest.main(verbosity=2)
