"""Paired effects and project-stratified focal-class cluster bootstrap."""
import math
import random
from collections import defaultdict
from statistics import mean


def quantile(values, probability):
    values = sorted(values)
    pos = (len(values) - 1) * probability
    lower = int(pos)
    upper = min(lower + 1, len(values) - 1)
    return values[lower] * (upper - pos) + values[upper] * (pos - lower) if upper != lower else values[lower]


def paired_bug_data(rows):
    pairs = defaultdict(dict)
    case_meta = {}
    for row in rows:
        key = (row['case'], row['repetition'])
        if row['condition'] in pairs[key]:
            raise ValueError('Duplicate scheduled condition')
        pairs[key][row['condition']] = row['detection']
        meta = (row['project'], row.get('focal_class_cluster', row['focal_class']))
        if row['case'] in case_meta and case_meta[row['case']] != meta:
            raise ValueError('Inconsistent case metadata across paired jobs')
        case_meta[row['case']] = meta
    bugs = defaultdict(list)
    for (case, repetition), pair in pairs.items():
        if set(pair) != {'B2', 'I'}:
            raise ValueError('Incomplete scheduled pair: ' + case)
        bugs[case].append(pair['I'] - pair['B2'])
    return [{'case': case, 'project': case_meta[case][0], 'focal_class': case_meta[case][1],
             'difference': mean(values), 'repetitions': len(values)} for case, values in bugs.items()]


def estimate(bugs):
    projects = defaultdict(list)
    for bug in bugs:
        projects[bug['project']].append(bug['difference'])
    return mean(mean(x) for x in projects.values())


def cluster_bootstrap(bugs, draws=20000, seed=20261127):
    """Keep all repetitions in a bug, all bugs in a class, and projects fixed.

    Estimate targets the equal-weight mean of per-project bug means. It is not an
    interval over a population of Java projects. Repeated focal classes are sampled
    as clusters within projects; resample entire observed class clusters.
    """
    rng = random.Random(seed)
    strata = defaultdict(lambda: defaultdict(list))
    for bug in bugs:
        strata[bug['project']][bug['focal_class']].append(bug['difference'])
    distributions = []
    for _ in range(draws):
        values = []
        for classes in strata.values():
            clusters = list(classes.values())
            sample = [rng.choice(clusters) for __ in clusters]
            values.append(mean(v for group in sample for v in group))
        distributions.append(mean(values))
    return {'estimate': estimate(bugs), 'ci95': [quantile(distributions, .025), quantile(distributions, .975)],
            'ci90': [quantile(distributions, .05), quantile(distributions, .95)],
            'draws': draws, 'seed': seed, 'resampling_unit': 'focal class within fixed project',
            'project_count': len(strata), 'bug_count': len(bugs),
            'class_count': sum(len(v) for v in strata.values()),
            'classes_per_project': {p: len(v) for p, v in strata.items()},
            'warning': 'Percentile intervals with few independent classes can under-cover; interpret with sensitivity bounds and no universal project claim.'}


def classify_effect(result, margin=.05):
    lo, hi = result['ci95']
    elo, ehi = result['ci90']
    if lo > margin:
        return 'practically_superior'
    if hi < -margin:
        return 'practically_inferior'
    if elo > -margin and ehi < margin:
        return 'within_prespecified_equivalence_region'
    return 'insufficient_precision'


def cluster_hoeffding_bound(bugs, alpha=.05):
    """Conservative bounded-variable check for independent focal-class clusters.

    Each bug-averaged difference lies in [-1,1]. Class clusters may contain
    arbitrarily dependent bugs. Independence is assumed only across classes
    within the three fixed projects. This is not a distribution-free solution
    when even distinct classes are dependent.
    """
    groups = defaultdict(lambda: defaultdict(int))
    for bug in bugs:
        groups[bug['project']][bug['focal_class']] += 1
    k = len(groups)
    squared_ranges = 0
    for classes in groups.values():
        n = sum(classes.values())
        squared_ranges += sum((2 * size / (k * n)) ** 2 for size in classes.values())
    radius = math.sqrt(squared_ranges * math.log(2 / alpha) / 2)
    value = estimate(bugs)
    return {'estimate': value, 'ci95': [max(-1, value-radius), min(1, value+radius)],
            'radius': radius, 'alpha': alpha, 'assumption': 'independent focal-class clusters; fixed projects'}


def guarded_decision(bootstrap, conservative, margin=.05):
    decision = classify_effect(bootstrap, margin)
    lo, hi = conservative['ci95']
    corroborated = ((decision == 'practically_superior' and lo > margin) or
                    (decision == 'practically_inferior' and hi < -margin) or
                    (decision == 'within_prespecified_equivalence_region' and lo > -margin and hi < margin))
    return decision if corroborated else 'insufficient_precision'
