"""Freeze a concrete main design and exact source code before any main request."""
import json
import re
import shutil
from collections import Counter

from run_experiment_v3 import CONFIG, create_schedule, context, prompt, sanitize_java_context
from v3_common import ROOT, RESULTS, source_family, sha256, utc, verify_framework, write_json


def freeze():
    directory = RESULTS / 'main'
    if (directory / 'design_lock.json').exists():
        raise RuntimeError('Main already frozen; do not overwrite it')
    for required in ['development/execution_summary.json', 'planning/power_simulations.json',
                     'harness_validation/summary.json', 'verification/pre_main_tests.json']:
        if not (RESULTS / required).exists():
            raise RuntimeError('Missing prerequisite: ' + required)
    controls = json.loads((RESULTS / 'harness_validation/summary.json').read_text())
    tests = json.loads((RESULTS / 'verification/pre_main_tests.json').read_text())
    if not controls['all_pass'] or tests['failures'] or tests['errors']:
        raise RuntimeError('Measurement controls/tests must pass before main')
    if (directory / 'jobs').exists():
        raise RuntimeError('Main job artifacts already exist before freeze')
    dev = json.loads((RESULTS / 'development/manifest.json').read_text())
    dev_families = {source_family(c['focal_class']) for c in dev['cases']}
    cases, screening, counts, families = [], [], {}, {}
    for project in ['Lang', 'Math', 'Cli']:
        pool = json.loads((RESULTS / 'screening' / (project + '.json')).read_text())
        if not pool['finished'] or len(pool['cases']) != 20:
            raise RuntimeError('Screening must finish with 20 eligible bugs: ' + project)
        counts[project] = len(pool['cases'])
        families[project] = len({source_family(c['focal_class']) for c in pool['cases']})
        screening.extend(pool['screening'])
        for original in pool['cases']:
            c = dict(original)
            if c['status'] != 'eligible' or source_family(c['focal_class']) in dev_families:
                raise RuntimeError('Ineligible or development-family leakage: ' + c['case'])
            raw = (RESULTS / 'preflight' / c['case'] / 'focal.java').read_text()
            if sha256(raw) != c['source_sha256']:
                raise RuntimeError('Extracted source changed: ' + c['case'])
            transformed = sanitize_java_context(raw)
            if re.search(r'\b(?:LANG|MATH|CLI)-\d+\b', transformed):
                raise RuntimeError('Issue identifier still in context: ' + c['case'])
            c.update(focal_class_cluster=source_family(c['focal_class']),
                     generation_context_sha256=sha256(transformed),
                     generation_context_chars=len(transformed),
                     input_transformation='uniform Java comment removal v1')
            # Structural information-flow check, not a contamination guarantee.
            for stage in ['code', 'plan']:
                text = prompt(c, stage)
                if c['case'] in text or c['revision_fixed'] in text or c['revision_buggy'] in text:
                    raise RuntimeError('Evaluation metadata leaked into prompt')
            target = directory / 'contexts' / (c['case'] + '.java')
            target.parent.mkdir(parents=True, exist_ok=True)
            target.write_text(transformed)
            cases.append(c)
    manifest = {'phase': 'main', 'created_utc': utc(), 'projects': ['Lang', 'Math', 'Cli'],
                'cases': cases, 'screening': screening, 'project_bug_counts': counts,
                'project_source_family_counts': families, 'environment': verify_framework(),
                'holdout': 'development source families excluded, normalizing lang3/math3 package versions',
                'selection_seed': 'v3-defects4j-selection-20261127',
                'resource_limited': True, 'adequately_powered_90_percent': False}
    write_json(directory / 'manifest.json', manifest)
    schedule = create_schedule(manifest, 2)
    calls = sum(1 if j['condition'] == 'B2' else 2 for j in schedule)
    ledger = json.loads((RESULTS / 'request_budget.json').read_text())
    if ledger['generation_attempts'] + calls > ledger['max_generation_attempts']:
        raise RuntimeError('Nominal schedule exceeds remaining fresh request ceiling')
    files = ['run_experiment_v3.py', 'evaluate_v3.py', 'v3_common.py', 'v3_junit_runner.java',
             'prepare_v3.py', 'screen_v3.py', 'stats_v3.py', 'analyze_results_v3.py',
             'simulate_design_v3.py', 'freeze_main_v3.py', 'EXPERIMENT_PROTOCOL_V3.md',
             'PROTOCOL_AMENDMENTS_V3.md']
    hashes = {}
    archive = directory / 'locked_code'
    archive.mkdir(exist_ok=True)
    for name in files:
        hashes[name] = sha256(ROOT / name)
        shutil.copy2(ROOT / name, archive / name)
    design = {'frozen_utc': utc(), 'jobs': len(schedule), 'bugs': len(cases), 'repetitions': 2,
              'project_bug_counts': counts, 'project_source_family_counts': families,
              'nominal_generation_calls': calls, 'request_ledger_at_freeze': ledger,
              'practical_margin': .05, 'config': CONFIG, 'source_hashes': hashes,
              'manifest_sha256': sha256(directory / 'manifest.json'),
              'power_simulation_sha256': sha256(RESULTS / 'planning/power_simulations.json'),
              'protocol_sha256': hashes['EXPERIMENT_PROTOCOL_V3.md'],
              'endpoint': 'stable historical detection with recorded automated relevance audit',
              'estimator': 'equal-project mean of bug-averaged paired I-minus-B2',
              'interval': 'source-family cluster bootstrap within fixed project; conservative independent-family guard',
              'main_outcomes_used_to_design': False, 'no_new_model_request': True}
    write_json(directory / 'design_lock.json', design)
    # Same schema the runner verifies. Creating it now makes the schedule concrete.
    write_json(directory / 'schedule_lock.json', {'created_utc': utc(), 'phase': 'main',
        'config': CONFIG, 'manifest_sha256': design['manifest_sha256'], 'jobs': schedule,
        'source_hashes': {n: hashes[n] for n in ['run_experiment_v3.py', 'evaluate_v3.py', 'v3_junit_runner.java', 'v3_common.py']}})
    print(json.dumps({k: design[k] for k in ['frozen_utc', 'jobs', 'bugs', 'repetitions',
          'project_bug_counts', 'project_source_family_counts', 'nominal_generation_calls']}, indent=2))


if __name__ == '__main__':
    freeze()
