"""Analyze every locked scheduled job, with a recorded relevance audit."""
import argparse
import csv
import json
from collections import Counter, defaultdict
from statistics import mean

from stats_v3 import paired_bug_data, cluster_bootstrap, cluster_hoeffding_bound, guarded_decision
from v3_common import RESULTS, ROOT, sha256, source_family, utc, write_json


def analyze(phase, draws=20000):
    directory = RESULTS / phase
    manifest = json.loads((directory / 'manifest.json').read_text())
    lock = json.loads((directory / 'schedule_lock.json').read_text())
    if sha256(directory / 'manifest.json') != lock['manifest_sha256']:
        raise RuntimeError('Manifest changed after scheduling')
    cases = {c['case']: c for c in manifest['cases']}
    audit_path = directory / 'relevance_audit.json'
    audit = json.loads(audit_path.read_text()) if audit_path.exists() else {'entries': []}
    grades = {e['job_id']: e for e in audit['entries']}
    rows = []
    pending = []
    for job in lock['jobs']:
        dest = directory / 'jobs' / job['job_id']
        path = dest / 'result.json'
        if not path.exists():
            raise RuntimeError('Scheduled job lacks a final record: ' + job['job_id'])
        r = json.loads(path.read_text())
        if r['status'] == 'started':
            raise RuntimeError('Study still has an unfinished job: ' + job['job_id'])
        evpath = dest / 'evaluation/evaluation.json'
        ev = json.loads(evpath.read_text()) if evpath.exists() else {}
        classification = ev.get('classification', r['status'])
        candidate = classification == 'candidate_detection'
        grade = grades.get(job['job_id'])
        detected = False
        if candidate:
            if grade is None:
                pending.append(job['job_id'])
            else:
                if grade['suite_sha256'] != ev['suite_sha256']:
                    raise RuntimeError('Adjudication refers to a different generated suite')
                if grade.get('decision') not in ['accept', 'reject', 'uncertain']:
                    raise ValueError('Unknown audit decision')
                detected = grade['decision'] == 'accept'
        case = cases[job['case']]
        fixed_runs = ev.get('fixed', [])
        fixed_pass = len(fixed_runs) == lock['config']['stability_repeats'] and all(
            x.get('junit') and x['junit']['run_count'] > 0 and x['junit']['failure_count'] == 0
            and x['returncode'] == 0 and not x['timeout'] for x in fixed_runs)
        compiled = {}
        for revision in ['f', 'b']:
            compile_path = dest / ('evaluation/compile-' + revision + '.json')
            c = json.loads(compile_path.read_text()) if compile_path.exists() else None
            compiled[revision] = bool(c and not c['returncode'] and not c['timeout'])
        branch = ev.get('coverage', {}).get('counters', {}).get('BRANCH')
        if branch:
            denominator = branch['missed'] + branch['covered']
            coverage = branch['covered'] / denominator if denominator else None
        else:
            denominator, coverage = None, None
        attempts = [json.loads(p.read_text()) for p in dest.rglob('attempt-*.json')]
        input_tokens = sum(a.get('usage', {}).get('promptTokenCount', 0) for a in attempts)
        output_tokens = sum(a.get('usage', {}).get('candidatesTokenCount', 0) +
                            a.get('usage', {}).get('thoughtsTokenCount', 0) for a in attempts)
        rows.append(dict(job, project=case['project'], focal_class=case['focal_class'],
            focal_class_cluster=source_family(case['focal_class']),
            generation_status=r['status'], classification=classification,
            detection=int(detected), candidate_detection=int(candidate),
            relevance_decision=grade.get('decision') if grade else None,
            compiled_fixed=int(compiled['f']), compiled_buggy=int(compiled['b']),
            stable_fixed_pass=int(fixed_pass), branch_coverage=coverage,
            covered_branches=branch['covered'] if branch else None, total_branches=denominator,
            api_attempts=len(attempts), input_tokens=input_tokens, output_and_thinking_tokens=output_tokens,
            observed_price_equivalent_usd=(input_tokens + 6*output_tokens)*.25/1e6,
            conservatively_charged_units=r['charged_units'],
            api_latency_seconds=sum(a.get('latency_seconds', 0) for a in attempts),
            suite_sha256=ev.get('suite_sha256')))
    # Development reports the explicitly labeled candidate endpoint for planning.
    # Main may be described as final only when every candidate has a relevance audit.
    analysis_rows = [dict(r, detection=r['candidate_detection']) for r in rows] if phase == 'development' else rows
    bugs = paired_bug_data(analysis_rows)
    bootstrap = cluster_bootstrap(bugs, draws=draws)
    conservative = cluster_hoeffding_bound(bugs)
    decision = guarded_decision(bootstrap, conservative, margin=.05)
    summaries = {}
    projects = sorted({r['project'] for r in rows})
    for label, subset in [('overall', rows), *[(p, [r for r in rows if r['project'] == p]) for p in projects]]:
        summaries[label] = {}
        for cond in ['B2', 'I']:
            rs = [r for r in subset if r['condition'] == cond]
            values = [r['branch_coverage'] for r in rs if r['branch_coverage'] is not None]
            summaries[label][cond] = {'scheduled': len(rs), 'generated_suites': sum(r['generation_status'] == 'ok' for r in rs),
                'detections': sum(r['detection'] for r in rs), 'candidate_detections': sum(r['candidate_detection'] for r in rs),
                'compiled_fixed': sum(r['compiled_fixed'] for r in rs),
                'stable_fixed_pass': sum(r['stable_fixed_pass'] for r in rs),
                'conditional_branch_coverage_mean': mean(values) if values else None,
                'coverage_observed_suites': len(values), 'failure_breakdown': dict(Counter(r['classification'] for r in rs)),
                'api_attempts': sum(r['api_attempts'] for r in rs),
                'observed_price_equivalent_usd': sum(r['observed_price_equivalent_usd'] for r in rs),
                'conservative_price_equivalent_usd': sum(r['conservatively_charged_units'] for r in rs)*.25/1e6,
                'api_latency_seconds': sum(r['api_latency_seconds'] for r in rs)}
    status = 'development_only' if phase == 'development' else ('pending_relevance_audit' if pending else 'complete')
    report = {'analyzed_utc': utc(), 'phase': phase, 'status': status,
        'scheduled_jobs': len(rows), 'bugs': len(bugs), 'projects': projects,
        'endpoint': 'candidate stable historical differences (development only)' if phase == 'development' else 'stable historical detection with recorded automated relevance audit',
        'relevance_audit_metadata': {k: v for k, v in audit.items() if k != 'entries'},
        'pending_relevance_audits': pending, 'margin': .05,
        'point_estimate_I_minus_B2': bootstrap['estimate'], 'bootstrap': bootstrap,
        'independent_class_conservative_bound': conservative, 'decision': decision,
        'strong_claim_requires_both_intervals': True,
        'summaries': summaries, 'source_hashes': {'manifest': sha256(directory / 'manifest.json'),
            'schedule': sha256(directory / 'schedule_lock.json'),
            'analysis_code': sha256(ROOT / 'analyze_results_v3.py'), 'statistics_code': sha256(ROOT / 'stats_v3.py')}}
    out = directory / 'analysis'
    write_json(out / 'summary.json', report)
    write_json(out / 'paired_bugs.json', bugs)
    write_json(out / 'jobs.json', rows)
    with (out / 'jobs.csv').open('w', newline='') as stream:
        writer = csv.DictWriter(stream, fieldnames=list(rows[0]))
        writer.writeheader(); writer.writerows(rows)
    table = ['# V3 ' + phase + ' analysis', '',
             '| Project | Condition | Detected / scheduled | Candidate differences | Stable fixed pass |',
             '|---|---|---:|---:|---:|']
    for project in ['overall', *projects]:
        for cond in ['B2', 'I']:
            s = summaries[project][cond]
            table.append(f'| {project} | {cond} | {s["detections"]}/{s["scheduled"]} | {s["candidate_detections"]} | {s["stable_fixed_pass"]} |')
    table += ['', f'Paired equal-project I−B2 estimate: {100*bootstrap["estimate"]:.2f} percentage points.',
              f'Class-cluster bootstrap 95% interval: {[round(100*x,2) for x in bootstrap["ci95"]]}.',
              f'Conservative independent-class 95% bound: {[round(100*x,2) for x in conservative["ci95"]]}.',
              'Decision: ' + decision + '.', 'Status: ' + status + '.',
              'All scheduled non-deliveries remain in the operational denominator; absent-suite latent quality is not imputed.']
    (out / 'tables.md').write_text('\n'.join(table) + '\n')
    print('\n'.join(table))
    return report


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--phase', choices=['development', 'main'], required=True)
    p.add_argument('--bootstrap-draws', type=int, default=20000)
    args = p.parse_args()
    analyze(args.phase, args.bootstrap_draws)
