"""Audit retained operational numbers against raw legacy files, not summaries."""
import hashlib
import json
from pathlib import Path
import unittest


class LegacyProvenanceTests(unittest.TestCase):
    def test_legacy_sources_preserved(self):
        manifest = json.loads(Path('conference_results/legacy_20261115_sha256.json').read_text())
        for path, digest in manifest['files'].items():
            self.assertEqual(hashlib.sha256(Path(path).read_bytes()).hexdigest(),digest,path)

    def test_manuscript_legacy_count_and_usage_table(self):
        text = Path('manuscript_draft.md').read_text()
        audit_version = '## 5. Retrospective Results Audit' in text
        counts = []
        for path in sorted(Path('conference_results/20261115T064722Z').glob('R*_results.json')):
            result = json.loads(path.read_text())
            n = {c:len((result[c].get('parsed') or {}).get('tests',[])) for c in ('b0','b1','i')}
            counts.extend(n.values())
            tok = [result[c].get('usage',{}).get('totalTokenCount',0) for c in ('b0','b1')]
            tok.append(sum(result['i'].get(s,{}).get('usage',{}).get('totalTokenCount',0) for s in ('stage1','stage2')))
            unit = path.name[:3]
            cells = [unit,str(n['b0']),str(n['b1']),str(n['i']) if n['i'] else 'Missing',*[f'{x:,}' for x in tok]]
            if audit_version:
                self.assertIn('| '+' | '.join(cells)+' |',text)
        if audit_version:
            self.assertIn(f'All {sum(counts)} returned test records',text)
        else:
            self.assertIn(f'{sum(counts)} records (43 B0, 34 B1, 71 I)',text)
            run=Path('experiment_results_v2/main_31_v2_01')
            summary=json.loads((run/'summary.json').read_text())
            for c,r in summary['conditions'].items():
                cells=[c,f'{r["successful_jobs"]}/{r["planned"]}',str(r['available_units']),
                       str(r['generated_tests']),str(r['executed_tests']),str(r['oracle_matches'])]
                self.assertIn('| '+' | '.join(cells)+' |',text)


if __name__ == '__main__':
    unittest.main()
