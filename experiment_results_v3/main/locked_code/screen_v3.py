"""Prepare a bounded eligible pool in parallel, without any generated outcomes."""
import argparse
import json
from concurrent.futures import ThreadPoolExecutor
from prepare_v3 import candidates, inspect_bug, SEED
from v3_common import RESULTS, source_family, utc, write_json


def screen(project, limit, development_classes):
    selected, inspected = [], []
    for row in candidates(project):
        if {source_family(c) for c in row['modified_classes']} & development_classes:
            inspected.append({'case': project + '-' + row['bug.id'], 'status': 'excluded',
                              'reason': 'development_focal_class', 'selection_key': row['selection_key']})
            continue
        r = inspect_bug(project, row['bug.id'])
        inspected.append({k: r.get(k) for k in ['case', 'status', 'reason', 'selection_key']})
        if r['status'] == 'eligible':
            selected.append(r)
        write_json(RESULTS / 'screening' / (project + '.json'), {
            'project': project, 'selection_seed': SEED, 'requested_eligible': limit,
            'cases': selected, 'screening': inspected, 'finished': False,
            'updated_utc': utc()})
        if len(selected) == limit:
            break
    result = {'project': project, 'selection_seed': SEED, 'requested_eligible': limit,
              'cases': selected, 'screening': inspected, 'finished': True, 'updated_utc': utc()}
    write_json(RESULTS / 'screening' / (project + '.json'), result)
    print('SCREENED', project, 'ELIGIBLE', len(selected), 'INSPECTED', len(inspected), flush=True)
    return result


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--per-project', type=int, default=20)
    args = p.parse_args()
    dev = json.loads((RESULTS / 'development/manifest.json').read_text())
    classes = {source_family(c['focal_class']) for c in dev['cases']}
    with ThreadPoolExecutor(max_workers=3) as pool:
        futures = [pool.submit(screen, project, args.per_project, classes)
                   for project in ['Lang', 'Math', 'Cli']]
        for future in futures:
            future.result()
