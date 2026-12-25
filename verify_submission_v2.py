"""Final deterministic provenance and cross-artifact checks; no API calls."""
import argparse
import hashlib
import json
from pathlib import Path

import evaluate_v2 as ev
from run_experiment_v2 import atomic_json, assess_payload, strict_json


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    args=parser.parse_args()
    run=args.run
    manifest=strict_json((run/'manifest.json').read_text())
    checks,issues={},[]
    preservation=strict_json(Path('conference_results/legacy_20261115_sha256.json').read_text())
    checks['legacy_hashes_unchanged']=all(hashlib.sha256(Path(p).read_bytes()).hexdigest()==h for p,h in preservation['files'].items())
    hashes=manifest['source_sha256']
    checked=[p for p in hashes if Path(p).name in ('evaluate_v2.py','run_experiment_v2.py','analyze_results_v2.py','contracts_v2.json','benchmark_specs.json')]
    checks['primary_source_hashes_unchanged']=all(Path(p).is_file() and hashlib.sha256(Path(p).read_bytes()).hexdigest()==hashes[p] for p in checked)
    keys={(j['unit'],j['condition'],j['repeat']) for j in manifest['schedule']}
    checks['schedule_240_unique_jobs']=len(keys)==len(manifest['schedule'])==240
    runtime=strict_json((run/'execution.json').read_text())
    by_job={r['job_id']:r for r in runtime['suites']}
    quality_matches=True
    disagreements=[]
    model_versions=set()
    for path in run.glob('attempt-*.json'):
        row=strict_json(path.read_text())
        if row.get('model_version'):
            model_versions.add(row['model_version'])
    for job in manifest['schedule']:
        data=strict_json((run/(job['job_id']+'.json')).read_text())
        if data['status']!='ok':
            continue
        rules=data.get('stage1',{}).get('parsed',{}).get('rules')
        quality=assess_payload(ev,job['unit'],data['parsed'],rules)
        quality_matches &= quality==data['quality']
        rows=by_job[job['job_id']]['execution']['results']
        for q,r in zip(quality['semantic_only']['results'],rows):
            if q['valid'] and r['oracle_match'] is not True:
                disagreements.append(dict(job,test_index=q['index'],runtime=r))
    checks['stored_quality_reproduces']=bool(quality_matches)
    checks['single_returned_model_label']=len(model_versions)==1
    requested=manifest['config']['model']
    checks['returned_model_matches_requested']=bool(model_versions) and all(v==requested or v.startswith(requested+'-') for v in model_versions)
    ledger=strict_json(Path('experiment_results_v2/request_budget.json').read_text())
    checks['global_reservations_within_400']=0 <= ledger['reserved'] <= 400
    mutation=strict_json((run/'mutation/results.json').read_text())
    checks['common_pit_mutant_identities']=mutation['common_mutant_set_verified']
    checks['clock_filtered_subset_same_all_arms']=mutation.get('clock_stable_subset_verified',False)
    log=Path('manuscript_draft.log')
    checks['latex_no_overfull_boxes']=log.exists() and 'Overfull \\hbox' not in log.read_text(errors='replace') and 'Overfull \\vbox' not in log.read_text(errors='replace')
    issues.extend(k for k,v in checks.items() if not v)
    output={'checks':checks,'blocking_check_failures':issues,'model_labels':sorted(model_versions),
            'request_reservations':ledger['reserved'],
            'requirement_model_vs_java_cases_needing_review':disagreements,
            'human_annotation':'not_assumed_completed','public_archive':'not_assumed_available',
            'interpretation':'Passing deterministic checks is not independent peer review or conference acceptance.'}
    atomic_json(run/'verification.json',output)
    print(json.dumps(output,indent=2))
    if issues:
        raise SystemExit(1)


if __name__=='__main__':
    main()
