"""Outcome-blind benchmark eligibility checks and fixed-source extraction.

No LLM call. Generated-test outcomes never enter eligibility or ordering.
"""
import argparse
import csv
import json
import re
from pathlib import Path

from v3_common import (ROOT, RESULTS, TOOLS, WORK, D4J_COMMIT, defects4j,
                       export_property, sha256, source_family, utc, verify_framework, write_json)

SEED = 'v3-defects4j-selection-20261127'


def candidates(project):
    folder = TOOLS / 'defects4j/framework/projects' / project
    rows = list(csv.DictReader((folder / 'active-bugs.csv').open()))
    for row in rows:
        bid = row['bug.id']
        row['modified_classes'] = (folder / 'modified_classes' / (bid + '.src')).read_text().splitlines()
        row['selection_key'] = sha256(f'{SEED}/{project}/{bid}')
    return sorted(rows, key=lambda r: r['selection_key'])


def inspect_bug(project, bug_id, max_context_chars=40000):
    case = f'{project}-{bug_id}'
    dest = RESULTS / 'preflight' / case
    result_path = dest / 'result.json'
    if result_path.exists():
        prior = json.loads(result_path.read_text())
        if prior['status'] != 'started':
            return prior
        # A preflight interruption has no generated outcome to select. Preserve
        # its intent and complete the environment checks instead of dropping it.
        history = dest / 'interrupted-preflight.json'
        if not history.exists():
            write_json(history, prior)
    dest.mkdir(parents=True, exist_ok=True)
    row = next(r for r in candidates(project) if r['bug.id'] == str(bug_id))
    result = {'case': case, 'project': project, 'bug_id': str(bug_id),
              'framework_commit': D4J_COMMIT, 'selection_key': row['selection_key'],
              'revision_buggy': row['revision.id.buggy'],
              'revision_fixed': row['revision.id.fixed'],
              'modified_classes': row['modified_classes'], 'started_utc': utc(),
              'status': 'started', 'max_context_chars': max_context_chars}
    write_json(result_path, result)
    try:
        if len(row['modified_classes']) != 1:
            raise ValueError('not_exactly_one_modified_class')
        focal = row['modified_classes'][0]
        result['focal_class'] = focal
        checkouts = {}
        # Fixed first: all eligibility decisions precede model outcomes.
        for suffix in ('f', 'b'):
            checkout = (WORK / 'checkouts' / (case + suffix)).resolve()
            checkout.parent.mkdir(parents=True, exist_ok=True)
            checkouts[suffix] = str(checkout)
            if not (checkout / 'defects4j.build.properties').exists():
                r = defects4j(['checkout', '-p', project, '-v', str(bug_id) + suffix,
                              '-w', str(checkout)], ROOT,
                             dest / ('checkout-' + suffix + '.json'), timeout=600)
                if r['returncode'] or r['timeout']:
                    raise ValueError('checkout_failure_' + suffix)
            if suffix == 'f':
                source_dir = export_property(checkout, 'dir.src.classes', dest)
                source = checkout / source_dir / (focal.replace('.', '/') + '.java')
                if not source.is_file():
                    raise ValueError('missing_focal_source')
                text = source.read_text(errors='replace')
                # Remove only the opening license block. Preserve all API docs
                # and executable source; never select methods or edited lines.
                text = re.sub(r'\A\s*/\*.*?\*/\s*', '', text, count=1, flags=re.S)
                if len(text) > max_context_chars:
                    result['context_chars'] = len(text)
                    raise ValueError('focal_source_exceeds_context_limit')
                (dest / 'focal.java').write_text(text)
                result.update(source_relative=str(source.relative_to(checkout)),
                              context_chars=len(text), source_sha256=sha256(text),
                              package=focal.rsplit('.', 1)[0])
            props = {}
            for prop in ['dir.bin.classes', 'dir.bin.tests', 'cp.compile', 'tests.trigger']:
                props[prop] = export_property(checkout, prop, dest / suffix)
            # Verify every triggering test on both revisions, not just a build.
            triggers = props['tests.trigger'].splitlines()
            if not triggers:
                raise ValueError('no_trigger_metadata')
            trigger_results = []
            for n, trigger in enumerate(triggers):
                r = defects4j(['test', '-t', trigger, '-w', str(checkout)], checkout,
                             dest / f'{suffix}/trigger-{n}.json', timeout=300)
                m = re.search(r'Failing tests:\s*(\d+)', r['stdout'] + r['stderr'])
                if r['timeout'] or not m:
                    raise ValueError('trigger_environment_failure_' + suffix)
                failures = int(m.group(1))
                if (suffix == 'f' and failures != 0) or (suffix == 'b' and failures == 0):
                    raise ValueError('trigger_not_reproduced_' + suffix)
                trigger_results.append({'test': trigger, 'failures': failures})
            props['trigger_verification'] = trigger_results
            result[suffix] = props
        result['checkouts'] = checkouts
        result['status'] = 'eligible'
    except (ValueError, RuntimeError, OSError) as error:
        result.update(status='excluded', reason=str(error), error_type=type(error).__name__)
    result['finished_utc'] = utc()
    write_json(result_path, result)
    print(json.dumps({k: result.get(k) for k in ['case', 'status', 'reason', 'focal_class', 'context_chars']}), flush=True)
    return result


def select(projects, n_per_project, phase):
    selected, inspected = [], []
    # Development cases are permanently excluded from main selection, including
    # different bugs in the same focal class to avoid class-level prompt tuning.
    development = RESULTS / 'development/manifest.json'
    dev = json.loads(development.read_text())['cases'] if development.exists() else []
    dev_classes = {source_family(r['focal_class']) for r in dev}
    for project in projects:
        count = 0
        for row in candidates(project):
            if phase == 'main' and {source_family(c) for c in row['modified_classes']} & dev_classes:
                inspected.append({'case': project + '-' + row['bug.id'],
                                  'status': 'excluded', 'reason': 'development_focal_class'})
                continue
            r = inspect_bug(project, row['bug.id'])
            inspected.append({k: r.get(k) for k in ['case', 'status', 'reason', 'selection_key']})
            if r['status'] == 'eligible':
                selected.append(r)
                count += 1
            if count == n_per_project:
                break
    manifest = {'phase': phase, 'created_utc': utc(), 'selection_seed': SEED,
                'framework_commit': D4J_COMMIT, 'requested_per_project': n_per_project,
                'projects': projects, 'cases': selected, 'screening': inspected,
                'environment': verify_framework()}
    target = RESULTS / phase / 'manifest.json'
    if target.exists():
        raise RuntimeError('Refusing to overwrite an existing phase manifest')
    write_json(target, manifest)
    print('MANIFEST', target, 'CASES', len(selected), flush=True)


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--project', nargs='+', default=['Lang'])
    p.add_argument('--bug')
    p.add_argument('--per-project', type=int, default=3)
    p.add_argument('--phase', choices=['development', 'main'], default='development')
    args = p.parse_args()
    write_json(RESULTS / 'environment/benchmark_environment.json', verify_framework())
    if args.bug:
        inspect_bug(args.project[0], args.bug)
    else:
        select(args.project, args.per_project, args.phase)
