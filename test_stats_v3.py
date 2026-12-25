"""Statistical contract checks using hand-calculated paired examples."""
import copy
import unittest
from stats_v3 import paired_bug_data, estimate, cluster_bootstrap, cluster_hoeffding_bound, guarded_decision
from v3_common import source_family


def pair(case, project, values, family=None):
    rows = []
    for rep, (b2, intervention) in enumerate(values):
        for c, y in [('B2', b2), ('I', intervention)]:
            rows.append(dict(case=case, project=project, repetition=rep,
                             condition=c, detection=y, focal_class=family or case))
    return rows


class StatisticsTests(unittest.TestCase):
    def test_repetitions_are_averaged_within_bug_before_project_weighting(self):
        rows = pair('a', 'Lang', [(0, 1), (0, 0)]) + pair('b', 'Math', [(1, 0), (1, 0)])
        bugs = paired_bug_data(rows)
        self.assertEqual(len(bugs), 2)
        self.assertEqual({r['case']: r['difference'] for r in bugs}, {'a': .5, 'b': -1})
        self.assertEqual(estimate(bugs), -.25)

    def test_projects_have_equal_weight_despite_unequal_bug_counts(self):
        rows = pair('a', 'Lang', [(0, 1)]) + pair('b', 'Lang', [(0, 0)]) + pair('c', 'Math', [(1, 0)])
        self.assertEqual(estimate(paired_bug_data(rows)), -.25)

    def test_incomplete_or_duplicate_pair_is_rejected(self):
        rows = pair('a', 'Lang', [(0, 1)])
        with self.assertRaises(ValueError):paired_bug_data(rows[:1])
        with self.assertRaises(ValueError):paired_bug_data(rows + rows[:1])

    def test_mismatched_pair_metadata_is_rejected(self):
        rows = pair('a', 'Lang', [(0, 1)])
        rows[1]['project'] = 'Math'
        with self.assertRaises(ValueError):paired_bug_data(rows)

    def test_class_clusters_are_kept_together(self):
        bugs = paired_bug_data(pair('a', 'Lang', [(0, 1)], 'same') +
                               pair('b', 'Lang', [(1, 0)], 'same'))
        report = cluster_bootstrap(bugs, draws=100)
        self.assertEqual(report['class_count'], 1)
        self.assertEqual(report['ci95'], [0, 0])
        self.assertEqual(cluster_hoeffding_bound(bugs)['ci95'], [-1, 1])

    def test_zero_events_do_not_have_a_zero_width_conservative_interval(self):
        bugs = paired_bug_data(pair('a', 'Lang', [(0, 0), (0, 0)]) +
                               pair('b', 'Math', [(0, 0), (0, 0)]))
        interval = cluster_hoeffding_bound(bugs)['ci95']
        self.assertLess(interval[0], -.05)
        self.assertGreater(interval[1], .05)
        self.assertEqual(guarded_decision(cluster_bootstrap(bugs, draws=50),
                                         cluster_hoeffding_bound(bugs)), 'insufficient_precision')

    def test_more_repetitions_do_not_invent_new_class_clusters(self):
        bugs = paired_bug_data(pair('a', 'Lang', [(0, 1)] * 100))
        self.assertEqual(cluster_bootstrap(bugs, draws=20)['class_count'], 1)

    def test_package_migration_does_not_create_a_new_source_family(self):
        self.assertEqual(source_family('org.apache.commons.lang3.LocaleUtils'),
                         source_family('org.apache.commons.lang.LocaleUtils'))
        self.assertEqual(source_family('org.apache.commons.math3.fraction.Fraction'),
                         source_family('org.apache.commons.math.fraction.Fraction'))
        self.assertNotEqual(source_family('org.apache.commons.cli2.CommandLine'),
                            source_family('org.apache.commons.cli.CommandLine'))


if __name__ == '__main__':
    unittest.main(verbosity=2)
