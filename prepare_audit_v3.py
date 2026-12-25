"""Collect stable candidate evidence without changing tests or assigning grades."""
import difflib
import json
from pathlib import Path

from v3_common import RESULTS, sha256, utc, write_json


def prepare():
    directory = RESULTS / 'main'
    manifest = json.loads((directory / 'manifest.json').read_text())
    lock = json.loads((directory / 'schedule_lock.json').read_text())
    cases = {c['case']: c for c in manifest['cases']}
    entries = []
    for job in lock['jobs']:
        dest = directory / 'jobs' / job['job_id']
        path = dest / 'evaluation/evaluation.json'
        if not path.exists():
            continue
        ev = json.loads(path.read_text())
        if ev['classification'] != 'candidate_detection':
            continue
        c = cases[job['case']]
        source = (dest / 'GeneratedRegressionTest.java').read_text()
        if sha256(source) != ev['suite_sha256']:
            raise RuntimeError('Candidate suite changed: ' + job['job_id'])
        fixed_path = Path(c['checkouts']['f']) / c['source_relative']
        buggy_path = Path(c['checkouts']['b']) / c['source_relative']
        if not fixed_path.exists() or not buggy_path.exists():
            fixed_path = directory / 'audit_sources' / c['case'] / 'fixed.java'
            buggy_path = directory / 'audit_sources' / c['case'] / 'buggy.java'
        fixed = fixed_path.read_text()
        buggy = buggy_path.read_text()
        repair = ''.join(difflib.unified_diff(buggy.splitlines(True), fixed.splitlines(True),
                                             fromfile='buggy.java', tofile='fixed.java'))
        audit_dir = directory / 'audit_evidence' / job['job_id']
        audit_dir.mkdir(parents=True, exist_ok=True)
        if (audit_dir / 'evidence.json').exists():
            prior = json.loads((audit_dir / 'evidence.json').read_text())
            for key, value in [('suite_sha256', sha256(source)), ('fixed_source_sha256', sha256(fixed)),
                               ('buggy_source_sha256', sha256(buggy)), ('repair_sha256', sha256(repair))]:
                if prior[key] != value:
                    raise RuntimeError('Review evidence differs from existing pack: ' + job['job_id'])
        (audit_dir / 'repair.diff').write_text(repair)
        failures = ev['buggy'][0]['junit']['failures']
        details = dict(job, focal_class=c['focal_class'], suite_sha256=sha256(source),
            fixed_source_sha256=sha256(fixed), buggy_source_sha256=sha256(buggy),
            repair_sha256=sha256(repair), failures=failures,
            fixed_pass_repeats=len(ev['fixed']), buggy_fail_repeats=len(ev['buggy']))
        write_json(audit_dir / 'evidence.json', details)
        text = ('# ' + job['job_id'] + '\n\n## Failing behavior\n\n```json\n' +
                json.dumps(failures, indent=2) + '\n```\n\n## Repair\n\n```diff\n' +
                repair + '\n```\n\n## Unchanged generated suite\n\n```java\n' + source + '\n```\n')
        (audit_dir / 'review.md').write_text(text)
        entries.append(details)
    write_json(directory / 'audit_evidence/index.json', {
        'created_utc': utc(), 'purpose': 'Evidence collection only; no automatic relevance decisions',
        'entries': entries})
    print(json.dumps({'candidate_jobs': len(entries), 'job_ids': [r['job_id'] for r in entries]}, indent=2))


if __name__ == '__main__':
    prepare()
