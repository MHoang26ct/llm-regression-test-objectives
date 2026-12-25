"""Prospective binary-endpoint planning; simulation is not experimental data."""
import argparse
import json
import math
import random
from statistics import mean, variance
from v3_common import RESULTS, utc, write_json


def simulate(n_per_project, repetitions, baseline, effect, icc, draws=1000, seed=20261127):
    """Beta latent class propensities, two bugs/class, paired Bernoulli jobs.

    Projects are fixed strata. Each class shares a latent propensity among its
    bugs and repetitions; half the paired draws use a common uniform variate.
    I probability is transformed to retain the stated marginal risk difference.
    Planning intervals use a normal approximation to class-cluster means and
    are explicitly distinct from final percentile-bootstrap intervals.
    """
    rng = random.Random(seed)
    detections = practical = equivalence = conservative_practical = conservative_equivalence = 0
    widths, observed = [], []
    for _ in range(draws):
        project_means, variances = [], []
        for offset in [-.05, 0, .05]:
            p = min(.85, max(.05, baseline + offset))
            concentration = 1 / icc - 1
            groups = []
            for index in range(0, n_per_project, 2):
                pb = rng.betavariate(p * concentration, (1-p) * concentration)
                pi = pb + effect * (1-pb) / (1-p) if effect >= 0 else pb * (1 + effect/p)
                values = []
                for _bug in range(min(2, n_per_project-index)):
                    for _rep in range(repetitions):
                        u = rng.random()
                        v = u if rng.random() < .5 else rng.random()
                        values.append(int(v < pi) - int(u < pb))
                groups.append(mean(values))
            project_means.append(mean(groups))
            variances.append(variance(groups) / len(groups))
        value = mean(project_means)
        se = math.sqrt(sum(variances)) / 3
        observed.append(value)
        widths.append(2 * 1.96 * se)
        detections += value - 1.96*se > 0
        practical += value - 1.96*se > .05
        equivalence += value - 1.645*se > -.05 and value + 1.645*se < .05
        # The main decision also requires an independent-class Hoeffding bound.
        # Equal two-bug classes give equal cluster weights in these scenarios.
        radius = math.sqrt(2*math.log(2/.05) / (3*math.ceil(n_per_project/2)))
        conservative_practical += value - radius > .05 and value - 1.96*se > .05
        conservative_equivalence += value - radius > -.05 and value + radius < .05 and value - 1.645*se > -.05 and value + 1.645*se < .05
    return {'bugs': 3*n_per_project, 'bugs_per_project': n_per_project,
            'repetitions': repetitions, 'baseline': baseline, 'true_marginal_difference': effect,
            'latent_class_icc': icc, 'class_size': 2, 'paired_shared_uniform_probability': .5,
            'simulation_draws': draws, 'seed': seed, 'mean_observed_difference': mean(observed),
            'power_positive_difference': detections/draws,
            'power_exceeding_5pp': practical/draws,
            'probability_90ci_inside_5pp': equivalence/draws,
            'power_main_practical_superiority_rule': conservative_practical/draws,
            'power_main_equivalence_rule': conservative_equivalence/draws,
            'independent_class_bound_radius': radius,
            'mean_95ci_width': mean(widths),
            'monte_carlo_se_at_90_percent_power': math.sqrt(.9*.1/draws)}


def main(draws):
    pilot = RESULTS / 'development/execution_summary.json'
    if not pilot.exists():
        raise RuntimeError('Pilot must finish before using its endpoint for planning')
    manifest = json.loads((RESULTS / 'development/manifest.json').read_text())
    jobs = list((RESULTS / 'development/jobs').glob('*/result.json'))
    data = [json.loads(p.read_text()) for p in jobs]
    counts = {c: {'scheduled': sum(r['condition'] == c for r in data),
                  'candidate_detections': sum(r['condition'] == c and r.get('evaluation_classification') == 'candidate_detection' for r in data)} for c in ['B2','I']}
    # Pilot is too small for a plug-in ICC estimate. Use sensitivity scenarios.
    smoothed = (counts['B2']['candidate_detections'] + .5) / (counts['B2']['scheduled'] + 1)
    baselines = sorted(set([round(min(.6, max(.1, smoothed)), 3), .1, .3]))
    results = []
    for n in [10, 20, 40, 80, 160, 320]:
        for baseline in baselines:
            for effect in [0, .05, .15]:
                for icc in [.2, .6]:
                    results.append(simulate(n, 2, baseline, effect, icc, draws=draws))
    report = {'created_utc': utc(), 'scope': 'prospective planning, not main experimental results',
              'pilot_counts': counts, 'pilot_bugs': len(manifest['cases']),
              'candidate_endpoint_only': True, 'margin': .05, 'target_power': .9,
              'interval_approximation': 'normal class-cluster approximation for bootstrap component; main strong claims additionally require the independent-class Hoeffding bound',
              'no_guarantee': 'Actual main uncertainty depends on class counts, imbalance and endpoint rates; pilot does not estimate these reliably.',
              'scenarios': results}
    write_json(RESULTS / 'planning/power_simulations.json', report)
    for n in [60, 240, 960]:
        selected = [r for r in results if r['bugs'] == n and r['baseline'] == .3]
        for r in selected:
            if r['true_marginal_difference'] in [0, .15]:
                print(json.dumps(r), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--draws', type=int, default=1000)
    main(p.parse_args().draws)
