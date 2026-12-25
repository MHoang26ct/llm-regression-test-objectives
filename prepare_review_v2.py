"""Prepare masked human-review samples. Does not manufacture human judgments."""
import argparse
import csv
import json
import random
from evaluate_v2 import interface_notes
from collections import defaultdict
from pathlib import Path
from run_experiment_v2 import atomic_json, strict_json


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run', type=Path)
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--per-condition', type=int, default=15)
    parser.add_argument('--seed', type=int, default=20261119)
    args = parser.parse_args()
    if args.per_condition < 1:
        parser.error('Sample count must be positive')
    manifest = strict_json((args.run/'manifest.json').read_text())
    units = {u['id']:u for u in strict_json(Path('benchmark/benchmark_specs.json').read_text())['units']}
    pool = defaultdict(list)
    for job in manifest['schedule']:
        path = args.run/(job['job_id']+'.json')
        if not path.exists():
            continue
        result = strict_json(path.read_text())
        if result['status'] != 'ok':
            continue
        for index, test in enumerate(result['parsed']['tests']):
            pool[job['condition']].append((job, index, test))
    rng = random.Random(args.seed)
    selected = []
    for condition, rows in sorted(pool.items()):
        selected.extend(rng.sample(rows, min(args.per_condition, len(rows))))
    rng.shuffle(selected)
    args.output.mkdir(parents=True, exist_ok=False)
    keys, records = [], []
    for i, (job, index, test) in enumerate(selected, 1):
        review_id = f'REVIEW-{i:04d}'
        body = {k:v for k,v in test.items() if k not in ('id','rule_ids','rule_basis')}
        records.append({'review_id':review_id, 'requirement':units[job['unit']]['requirement_text'],
                        'interface_conventions':interface_notes(job['unit']),
                        'test':body, 'gold_rubric':units[job['unit']]['gold_rules']})
        keys.append({'review_id':review_id, **job, 'test_index':index,
                     'sampling_probability':min(args.per_condition,len(pool[job['condition']]))/len(pool[job['condition']])})
    atomic_json(args.output/'review_packet.json', {'instructions':
        'Judge concrete inputs, supported oracle and gold coverage without consulting automatic scores or condition key. '
        'Mark unclear cases unresolved; do not invent missing values. Rule-ID artifacts are intentionally removed, '
        'so this packet does not assess semantic traceability. Initial samples include invalid tests, not only passing ones.',
        'records':records})
    atomic_json(args.output/'PRIVATE_condition_key.json',keys)
    with (args.output/'annotations.csv').open('w') as stream:
        fields = ['review_id','concrete_input_yes_no_unclear','oracle_supported_yes_no_unclear','covered_gold_ids','notes']
        writer = csv.DictWriter(stream,fieldnames=fields); writer.writeheader()
        for record in records:
            writer.writerow({'review_id':record['review_id']})
    print(f'{len(records)} masked records; annotations blank. Do not send PRIVATE_condition_key.json to annotators.')


if __name__ == '__main__':
    main()
