"""Write a local checksum inventory after successful V3 manuscript verification."""
import json
from pathlib import Path

from v3_common import ROOT, RESULTS, sha256, utc, write_json


def seal():
    report = json.loads((RESULTS / 'verification/final_verification.json').read_text())
    if not report['all_checks_pass']:
        raise RuntimeError('Finish manuscript verification before sealing artifacts')
    for name, expected in report['artifact_hashes'].items():
        if sha256(ROOT / name) != expected:
            raise RuntimeError('Artifact changed after verification: ' + name)
    names = ['manuscript_v3.md', 'manuscript_v3.tex', 'manuscript_v3.pdf',
        'SUPPLEMENT_V3.md', 'SUPPLEMENT_V3.pdf', 'README_REPRODUCE_V3.md',
        'QA_V3.md', 'MANUSCRIPT_EVIDENCE_V3.md', 'RESEARCH_DIRECTION_V3.md',
        'EXPERIMENT_PROTOCOL_V3.md', 'DEVELOPMENT_PROTOCOL_V3.md',
        'PROTOCOL_AMENDMENTS_V3.md', 'LITERATURE_VERIFICATION_V3.md',
        'v3_common.py', 'prepare_v3.py', 'screen_v3.py', 'evaluate_v3.py',
        'run_experiment_v3.py', 'v3_junit_runner.java', 'stats_v3.py',
        'analyze_results_v3.py', 'simulate_design_v3.py', 'freeze_main_v3.py',
        'validate_harness_v3.py', 'recover_interrupted_v3.py', 'test_v3.py',
        'test_stats_v3.py', 'prepare_audit_v3.py', 'supplement_v3.py',
        'write_manuscript_v3.py', 'export_v3.py', 'export_ieee.py',
        'verify_manuscript_v3.py', 'figure_v3.py', 'requirements_v3.txt',
         'seal_artifacts_v3.py', 'verify_contexts_v3.py', 'inspect_context_metadata_v3.py',
         'restore_audit_sources_v3.py', 'record_relevance_review_v3.py']
    paths = [ROOT / n for n in names]
    paths += sorted(p for p in RESULTS.rglob('*') if p.is_file() and not p.name.startswith('.pending-'))
    paths += sorted(p for p in (ROOT / 'figures_v3').glob('*') if p.is_file())
    entries = []
    for p in paths:
        entries.append({'path': str(p.relative_to(ROOT)), 'bytes': p.stat().st_size, 'sha256': sha256(p)})
    target = ROOT / 'ARTIFACTS_V3_SHA256.json'
    write_json(target, {'created_utc': utc(), 'scope': 'Local V3 reproduction inventory; not a public deposit or archive DOI',
        'excluded': ['credentials', '.tools/', '.work_v3/', 'V2 results/manuscript', 'HANDOFF.md'],
        'files': entries})
    print(json.dumps({'inventory': target.name, 'files': len(entries),
                      'total_bytes': sum(e['bytes'] for e in entries), 'sha256': sha256(target)}, indent=2))


if __name__ == '__main__':
    seal()
