"""Replay v2 analysis/execution, optional PIT, and prepare honest results report."""
import argparse
from collections import Counter, defaultdict
import json
from pathlib import Path
import subprocess
import sys

from analyze_results_v2 import summarize
from run_experiment_v2 import CONDITIONS, atomic_json, strict_json


def report(run, analysis, execution):
    lines = ['# V2 run report', '', f'Run: `{run}`', '',
             'Exploratory synthetic-benchmark results. Missing jobs are not coverage zero. '
             'Conditional quality can be selected by service/schema failures; inspect completion first.', '',
             '| Condition | Successful jobs / planned | Available units | Macro validated coverage | Java executed / generated in successful jobs | Oracle matches / executed |',
             '|---|---|---|---|---|---|']
    rows = {}
    for c in CONDITIONS:
        completion = next(r for r in analysis['completion'] if r['condition']==c)
        per_unit = [r for r in analysis['per_unit'] if r['condition']==c and r['metric']=='metrics.validated_rule_coverage']
        macro = sum(r['mean_exact_ratio']['value'] for r in per_unit)/len(per_unit) if per_unit else None
        runtime = [r['execution'] for r in execution['suites'] if r['condition']==c and r['execution'] is not None]
        total = sum(r['total'] for r in runtime)
        executed = sum(r['executed'] for r in runtime)
        matches = sum(r['oracle_matches'] for r in runtime)
        rows[c] = dict(successful_jobs=completion['statuses'].get('ok',0), planned=completion['planned'],
                       available_units=len(per_unit),macro_coverage=macro,
                       generated_tests=total,executed_tests=executed,oracle_matches=matches,
                       statuses=completion['statuses'])
        score = f'{100*macro:.2f}%' if macro is not None else 'Missing'
        lines.append(f'| {c} | {rows[c]["successful_jobs"]}/{completion["planned"]} | {len(per_unit)} | {score} | {executed}/{total} | {matches}/{executed} |')
    lines += ['', '## Primary paired contrast', '']
    contrast = next((r for r in analysis['paired_differences'] if r['contrast']=='I minus B2' and r['metric']=='metrics.validated_rule_coverage'),None)
    if contrast:
        delta = 100*contrast['mean_unit_difference']['value']
        low,high = (100*x for x in contrast['unit_bootstrap_95_percentile_interval'])
        lines.append(f'I minus B2, mean paired-unit difference {delta:+.2f} percentage points; '
                     f'exploratory unit-bootstrap 95% percentile interval [{low:+.2f}, {high:+.2f}], '
                     f'{contrast["paired_units"]} paired units. Repeats match within unit before averaging. '
                     'This interval is descriptive, not proof of superiority or population representativeness.')
    else:
        lines.append('No primary paired estimate is available. Do not impute missing quality or replace this with another favorable contrast.')
    lines += ['', '## Completion statuses', '', '```json',json.dumps({c:r['statuses'] for c,r in rows.items()},indent=2),'```', '',
              '## Boundaries', '',
              '- Rule coverage is a finite authored rubric, not code coverage or exhaustive correctness.',
              '- Execution and assertion correctness are separate. Empty/invalid generated records are never repaired.',
              '- Conditional execution denominators cover returned schema-valid suites, not failed API jobs.',
              '- Structural traceability is not semantic evidence grounding; no completed independent human annotation is assumed.',
              '- One model and 12 development-exposed synthetic units limit generalization.',
              '- Staging adds a call and token budget. No isolated reconciliation mechanism is established.',
              '- PIT, when present, pools eligible repetitions by condition and must verify a common mutant identity set.', '']
    return '\n'.join(lines), rows, contrast


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    parser.add_argument('--mutation',action='store_true')
    parser.add_argument('--human-review',action='store_true')
    args = parser.parse_args()
    run = args.run.resolve()
    analysis = summarize(run)
    atomic_json(run/'analysis.json',analysis)
    execution_path = run/'execution.json'
    if not execution_path.exists():
        subprocess.run([sys.executable,'execute_tests_v2.py','--run',str(run),'--output',str(execution_path)],check=True)
    execution = strict_json(execution_path.read_text())
    text,rows,contrast = report(run,analysis,execution)
    (run/'summary.md').write_text(text)
    atomic_json(run/'summary.json',{'conditions':rows,'primary_contrast':contrast,'label':'exploratory'})
    if args.mutation:
        mutation_path = run/'mutation'
        if mutation_path.exists():
            if not (mutation_path/'results.json').exists():
                raise RuntimeError('Partial mutation directory exists. Inspect before retrying; no blind overwrite.')
        else:
            subprocess.run([sys.executable,'mutation_v2.py',str(run),'--output',str(mutation_path),'--execute'],check=True)
    if args.human_review and not (run/'human_review').exists():
        subprocess.run([sys.executable,'prepare_review_v2.py',str(run),'--output',str(run/'human_review')],check=True)
    print(text)


if __name__=='__main__':
    main()
