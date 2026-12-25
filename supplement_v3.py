"""Post-run descriptive checks; never change the frozen primary analysis."""
import json
import platform
import re
from collections import Counter, defaultdict
from datetime import datetime
from pathlib import Path
from statistics import mean, median

from stats_v3 import estimate, paired_bug_data
from v3_common import ROOT, RESULTS, sha256, utc, write_json


def summarize():
    d = RESULTS / 'main'
    design = json.loads((d / 'design_lock.json').read_text())
    manifest = json.loads((d / 'manifest.json').read_text())
    schedule = json.loads((d / 'schedule_lock.json').read_text())
    analysis = json.loads((d / 'analysis/summary.json').read_text())
    rows = json.loads((d / 'analysis/jobs.json').read_text())
    audit = json.loads((d / 'relevance_audit.json').read_text())
    if analysis['status'] != 'complete':
        raise RuntimeError('Finish all scheduled jobs and candidate audits first')
    checks = {name: sha256(ROOT / name) == expected for name, expected in design['source_hashes'].items()}
    checks['manifest'] = sha256(d / 'manifest.json') == design['manifest_sha256']
    checks['schedule_has_exactly_all_job_rows'] = (
        len(rows) == len(schedule['jobs']) == design['jobs'] and
        {r['job_id'] for r in rows} == {r['job_id'] for r in schedule['jobs']})
    checks['unique_job_ids'] = len({r['job_id'] for r in rows}) == len(rows)
    checks['all_candidate_jobs_audited_once'] = (
        {r['job_id'] for r in rows if r['candidate_detection']} ==
        {r['job_id'] for r in audit['entries']} and
        len({r['job_id'] for r in audit['entries']}) == len(audit['entries']))
    checks['no_job_token_cap_violation'] = all(r['conservatively_charged_units'] <= schedule['config']['job_cost_units'] for r in rows)
    checks['all_context_hashes_match'] = all(
        sha256(d / 'contexts' / (c['case'] + '.java')) == c['generation_context_sha256']
        for c in manifest['cases'])
    ledger = json.loads((RESULTS / 'request_budget.json').read_text())
    checks['global_attempt_cap_respected'] = ledger['generation_attempts'] <= ledger['max_generation_attempts']
    checks['global_reserved_unit_cap_respected'] = ledger['reserved_cost_units'] <= ledger['max_reserved_cost_units']
    cases = {c['case']: c for c in manifest['cases']}
    attempt_records, suite_counts, id_issues, audit_hash_checks = [], {}, [], []
    suite_hash_checks, classpath_checks = [], []
    for row in rows:
        dest = d / 'jobs' / row['job_id']
        result = json.loads((dest / 'result.json').read_text())
        for path in dest.rglob('attempt-*.json'):
            a = json.loads(path.read_text()); a['job_id'] = row['job_id']
            attempt_records.append(a)
        source_path = dest / 'GeneratedRegressionTest.java'
        if source_path.exists():
            source = source_path.read_text()
            suite_hash_checks.append(result['source_sha256'] == sha256(source))
            # Descriptive lexical check, not a Java-AST method count or exclusion.
            suite_counts[row['job_id']] = len(re.findall(r'@(?:org\.junit\.)?Test\b', source))
            if row['condition'] == 'I':
                plan = json.loads((dest / 'plan/parsed.json').read_text())
                allowed = {r['id'] for r in plan['rules']}
                cited = set(re.findall(r'\bR[1-9][0-9]*\b', source))
                if not cited or not cited <= allowed:
                    id_issues.append({'job_id': row['job_id'], 'allowed': sorted(allowed), 'cited': sorted(cited)})
        evpath = dest / 'evaluation/evaluation.json'
        if evpath.exists():
            ev = json.loads(evpath.read_text())
            suite_hash_checks.append(ev['suite_sha256'] == sha256(source_path))
            for revision, label in [('f', 'fixed'), ('b', 'buggy')]:
                if label + '_classpath' not in ev:
                    continue
                c = cases[row['case']]
                test_output = (Path(c['checkouts'][revision]) / c[revision]['dir.bin.tests']).resolve()
                classpath_checks.append(all(Path(p).resolve() != test_output and
                    test_output not in Path(p).resolve().parents for p in ev[label + '_classpath']))
        if result['status'] == 'started':
            raise RuntimeError('Unfinished job: ' + row['job_id'])
    for entry in audit['entries']:
        epath = d / 'audit_evidence' / entry['job_id'] / 'evidence.json'
        evidence = json.loads(epath.read_text())
        audit_hash_checks.append(all(entry[k] == evidence[k] for k in
                                    ['suite_sha256', 'repair_sha256', 'fixed_source_sha256', 'buggy_source_sha256']))
    checks['audit_hashes_match_collected_evidence'] = all(audit_hash_checks)
    checks['all_generated_suite_hashes_match'] = all(suite_hash_checks)
    checks['maintainer_test_output_absent_from_runtime'] = all(classpath_checks)
    checks['generation_attempt_numbers_unique'] = len({a['attempt'] for a in attempt_records}) == len(attempt_records)
    # Instruction adherence is reported separately. Do not invent a post-hoc
    # exclusion or change the frozen endpoint when a suite omits ID comments.
    adherence = {'all_suites_within_lexical_annotation_limit': all(
        v <= schedule['config']['max_test_methods'] for v in suite_counts.values()),
        'lexical_annotation_limit_violations': [k for k,v in suite_counts.items()
            if v > schedule['config']['max_test_methods']],
        'catalog_id_lexical_check_all_pass': not id_issues,
        'catalog_id_issues_count': len(id_issues),
        'note': 'Lexical descriptive checks; no post-hoc exclusion, repair or regeneration.'}
    low, high = [], []
    for row in rows:
        uncertain = row['relevance_decision'] == 'uncertain'
        low.append(dict(row, detection=int(row['condition'] == 'B2') if uncertain else row['detection']))
        high.append(dict(row, detection=int(row['condition'] == 'I') if uncertain else row['detection']))
    sensitivity = {'uncertain_jobs': sum(r['relevance_decision'] == 'uncertain' for r in rows),
        'point_estimate_lower': estimate(paired_bug_data(low)),
        'point_estimate_upper': estimate(paired_bug_data(high)),
        'meaning': 'Assign uncertain I=0/B2=1 for lower endpoint and I=1/B2=0 for upper endpoint; not sampling intervals.'}
    metrics = {}
    for cond in ['B2', 'I']:
        subset = [r for r in rows if r['condition'] == cond]
        attempts = [a for a in attempt_records if a['job_id'].endswith('-' + cond)]
        bug_hits = defaultdict(int)
        for r in subset:
            bug_hits[r['case']] = max(bug_hits[r['case']], r['detection'])
        available = [r['branch_coverage'] for r in subset if r['branch_coverage'] is not None]
        durations = [a['latency_seconds'] for a in attempts if 'latency_seconds' in a]
        generated_counts = [v for k, v in suite_counts.items() if k.endswith('-' + cond)]
        metrics[cond] = {
            'scheduled_jobs': len(subset), 'detections': sum(r['detection'] for r in subset),
            'unique_detected_bugs_in_two_repetitions': sum(bug_hits.values()),
            'unique_bug_denominator': len(bug_hits),
            'input_tokens': sum(r['input_tokens'] for r in subset),
            'output_and_thinking_tokens': sum(r['output_and_thinking_tokens'] for r in subset),
            'generation_attempts': len(attempts),
            'retry_attempts': sum(a.get('retry', 0) > 0 for a in attempts),
            'attempt_statuses': dict(Counter(a['status'] for a in attempts)),
            'returned_model_versions': dict(Counter(a.get('model_version', '<not returned>') for a in attempts)),
            'median_generation_attempt_seconds': median(durations) if durations else None,
            'mean_generation_attempt_seconds': mean(durations) if durations else None,
            'mean_api_seconds_per_scheduled_job': sum(r['api_latency_seconds'] for r in subset) / len(subset),
            'mean_observed_equivalent_usd_per_job': sum(r['observed_price_equivalent_usd'] for r in subset) / len(subset),
            'mean_charged_equivalent_usd_per_job': sum(r['conservatively_charged_units'] for r in subset) * .25e-6 / len(subset),
            'coverage_available': len(available), 'conditional_coverage_median': median(available) if available else None,
            'lexical_test_annotation_count_range': [min(generated_counts), max(generated_counts)] if generated_counts else None,
            'lexical_test_annotation_count_mean': mean(generated_counts) if generated_counts else None}
    screening = {p: {'considered': sum(r['case'].startswith(p + '-') for r in manifest['screening']),
        'selected': sum(c['project'] == p for c in manifest['cases']),
        'exclusions': dict(Counter(r.get('reason') for r in manifest['screening']
             if r['case'].startswith(p + '-') and r['status'] != 'eligible'))} for p in manifest['projects']}
    starts = [json.loads((d / 'jobs' / r['job_id'] / 'result.json').read_text())['started_utc'] for r in rows]
    finishes = [json.loads((d / 'jobs' / r['job_id'] / 'result.json').read_text()).get('finished_utc') for r in rows]
    report = {'created_utc': utc(), 'scope': 'Post-run descriptive supplement; frozen primary estimator unchanged',
        'integrity_checks': checks, 'all_integrity_checks_pass': all(checks.values()),
        'audit_decisions': dict(Counter(e['decision'] for e in audit['entries'])),
        'audit_sensitivity': sensitivity, 'instruction_adherence': adherence,
        'catalog_id_lexical_issues': id_issues,
        'metrics': metrics, 'screening': screening, 'environment': {'python': platform.python_version(), 'os': platform.platform()},
        'global_request_ledger': ledger,
        'generation_window_utc': [min(starts), max(v for v in finishes if v)],
        'source_hashes': {'supplement_code': sha256(ROOT / 'supplement_v3.py'), 'primary_summary': sha256(d / 'analysis/summary.json')}}
    write_json(d / 'analysis/supplement.json', report)
    print(json.dumps(report, indent=2))
    if not report['all_integrity_checks_pass']:
        raise RuntimeError('An integrity/protocol check needs explicit disclosure; inspect supplement.json')
    return report


if __name__ == '__main__':
    summarize()
