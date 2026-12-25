"""Retrieve pinned sources for post-run review without rebuilding or rerunning tests."""
import json
import re
import subprocess
import urllib.request
from pathlib import Path

from run_experiment_v3 import sanitize_java_context
from v3_common import D4J_COMMIT, RESULTS, sha256, utc, write_json


def fetch(url, destination):
    if destination.exists():
        return destination.read_bytes()
    with urllib.request.urlopen(url, timeout=60) as response:
        content = response.read()
    destination.parent.mkdir(parents=True, exist_ok=True)
    destination.write_bytes(content)
    return content


def restore():
    directory = RESULTS / 'main'
    manifest = json.loads((directory / 'manifest.json').read_text())
    candidates = set()
    for job in json.loads((directory / 'schedule_lock.json').read_text())['jobs']:
        path = directory / 'jobs' / job['job_id'] / 'evaluation/evaluation.json'
        if path.exists() and json.loads(path.read_text())['classification'] == 'candidate_detection':
            candidates.add(job['case'])
    records = []
    for case in manifest['cases']:
        if case['case'] not in candidates:
            continue
        dest = directory / 'audit_sources' / case['case']
        repository = {'Cli': 'cli', 'Lang': 'lang', 'Math': 'math'}[case['project']]
        source_url = ('https://raw.githubusercontent.com/apache/commons-' + repository + '/' +
                      case['revision_fixed'] + '/' + case['source_relative'])
        patch_url = ('https://raw.githubusercontent.com/rjust/defects4j/' + D4J_COMMIT +
                     '/framework/projects/' + case['project'] + '/patches/' + case['bug_id'] + '.src.patch')
        raw = fetch(source_url, dest / 'fixed.raw')
        try:
            fixed, encoding = raw.decode(), 'UTF-8'
        except UnicodeDecodeError:
            fixed, encoding = raw.decode('latin1'), 'ISO-8859-1, matching the recorded preflight hash'
        (dest / 'fixed.java').write_text(fixed)
        patch = fetch(patch_url, dest / 'defects4j.src.patch.raw')
        (dest / 'defects4j.src.patch').write_text(patch.decode(errors='replace'))
        unlicensed = re.sub(r'\A\s*/\*.*?\*/\s*', '', fixed, count=1, flags=re.S)
        if sha256(unlicensed) != case['source_sha256']:
            raise RuntimeError('Pinned source does not match preflight: ' + case['case'])
        if sha256(sanitize_java_context(unlicensed)) != case['generation_context_sha256']:
            raise RuntimeError('Pinned source does not match generation context: ' + case['case'])
        # Defects4J's source patch transforms the fixed revision into the seeded buggy revision.
        buggy_path = dest / 'buggy.java'
        if not buggy_path.exists():
            buggy_path.write_text(fixed)
            result = subprocess.run(['patch', '--batch', '--fuzz=0', str(buggy_path.resolve()),
                                     str((dest / 'defects4j.src.patch').resolve())],
                                    capture_output=True, text=True, timeout=30)
            write_json(dest / 'patch_application.json', {'returncode': result.returncode,
                       'stdout': result.stdout, 'stderr': result.stderr, 'restored_utc': utc()})
            if result.returncode:
                raise RuntimeError('Cannot apply exact pinned patch: ' + case['case'])
        prior = json.loads((directory / 'relevance_audit.json').read_text())['entries']
        for entry in prior:
            if entry['job_id'].startswith(case['case'] + '-r'):
                if (entry['fixed_source_sha256'] != sha256(fixed) or
                        entry['buggy_source_sha256'] != sha256(buggy_path)):
                    raise RuntimeError('Restored source differs from previous audit: ' + case['case'])
        records.append({'case': case['case'], 'source_url': source_url, 'patch_url': patch_url,
                        'fixed_source_sha256': sha256(fixed), 'buggy_source_sha256': sha256(buggy_path),
                        'raw_source_sha256': sha256(raw), 'patch_sha256': sha256(patch),
                        'source_decoding': encoding,
                        'preflight_and_context_hashes_match': True})
        print('Restored and hash-verified', case['case'], flush=True)
    write_json(directory / 'audit_sources/provenance.json', {'restored_utc': utc(),
               'purpose': 'Post-run review only; no generation, evaluation or eligibility changes',
               'records': records})


if __name__ == '__main__':
    restore()
