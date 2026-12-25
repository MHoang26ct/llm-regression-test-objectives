"""Post-freeze context check: compare javac output with debug data disabled.

This check never supplies feedback to generation or changes sample eligibility.
It compares each saved raw fixed focal class with its frozen sanitized context.
"""
import json
import os
from pathlib import Path

from evaluate_v3 import production_classpath
from v3_common import RESULTS, WORK, JAVA_HOME, command, sha256, utc, write_json


def verify():
    d = RESULTS / 'main'
    manifest = json.loads((d / 'manifest.json').read_text())
    records = []
    for case in manifest['cases']:
        name = case['case']
        raw = (RESULTS / 'preflight' / name / 'focal.java').read_text()
        clean = (d / 'contexts' / (name + '.java')).read_text()
        if sha256(raw) != case['source_sha256'] or sha256(clean) != case['generation_context_sha256']:
            raise RuntimeError('Context hash drift before bytecode check: ' + name)
        folder = (WORK / 'context_verification' / name).resolve()
        dest = RESULTS / 'verification/context_bytecode' / name
        outputs = {}
        compilation = {}
        filename = case['focal_class'].rsplit('.', 1)[-1] + '.java'
        for version, text in [('raw', raw), ('sanitized', clean)]:
            work = folder / version
            bins = work / 'classes'
            bins.mkdir(parents=True, exist_ok=True)
            src = work / filename; src.write_text(text)
            cp = os.pathsep.join(str(p) for p in production_classpath(case, 'f'))
            result = command([JAVA_HOME / 'bin/javac', '-J-Xmx512m', '-g:none',
                '-proc:none', '-implicit:none', '-encoding', 'UTF-8', '-cp', cp,
                '-d', bins, src], work, log=dest / (version + '-compile.json'), timeout=60)
            compilation[version] = result['returncode'] == 0 and not result['timeout']
            outputs[version] = {str(p.relative_to(bins)): sha256(p) for p in sorted(bins.rglob('*.class'))}
        record = {'case': name, 'raw_sha256': sha256(raw), 'sanitized_sha256': sha256(clean),
            'compiled': compilation, 'classfile_hashes': outputs,
            'identical_bytecode': all(compilation.values()) and bool(outputs['raw']) and outputs['raw'] == outputs['sanitized']}
        records.append(record)
        write_json(dest / 'comparison.json', record)
        print(name, 'identical_bytecode=' + str(record['identical_bytecode']), flush=True)
    report = {'checked_utc': utc(), 'purpose': 'Post-freeze descriptive context integrity; no outcome filtering or prompt changes',
        'method': 'javac Java11 -g:none -proc:none -implicit:none; identical source filename and classpath; compare all emitted classfiles',
        'cases': len(records), 'identical_cases': sum(r['identical_bytecode'] for r in records),
        'all_identical': all(r['identical_bytecode'] for r in records), 'records': records}
    write_json(RESULTS / 'verification/context_bytecode/summary.json', report)
    print(json.dumps({k:v for k,v in report.items() if k != 'records'}, indent=2), flush=True)


if __name__ == '__main__':
    verify()
