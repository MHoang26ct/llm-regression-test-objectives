"""Explain nonidentical classfiles without concealing the exact-byte comparison.

Javadoc @deprecated can emit Deprecated attributes even with -g:none. Compare
javap declarations/instructions/constants, and a separately normalized verbose
view. These are compiler-output diagnostics, not a formal proof of equivalence.
"""
import difflib
import json
import re

from v3_common import RESULTS, WORK, JAVA_HOME, command, utc, write_json


def normalize_verbose(text):
    lines = []
    for line in text.splitlines():
        stripped = line.strip()
        if stripped.startswith(('Classfile ', 'Last modified ', 'SHA-256 checksum ', 'MD5 checksum ')):
            continue
        if stripped == 'Deprecated: true' or re.match(r'#\d+\s+=\s+Utf8\s+Deprecated$', stripped):
            continue
        line = re.sub(r'#\d+', '#CP', line)
        line = re.sub(r'attributes: \d+', 'attributes: <count>', line)
        # javap aligns CP references in columns; padding changes with index width.
        lines.append(re.sub(r'\s+', ' ', line).strip())
    return '\n'.join(lines)


def inspect():
    root = RESULTS / 'verification/context_bytecode'
    original = json.loads((root / 'summary.json').read_text())
    records = []
    for rec in original['records']:
        if rec['identical_bytecode']:
            continue
        if not all(rec['compiled'].values()):
            records.append({'case': rec['case'], 'status': 'not_compilable_in_both_checks'})
            continue
        outputs = rec['classfile_hashes']
        changed = [k for k in set(outputs['raw']) | set(outputs['sanitized'])
                   if outputs['raw'].get(k) != outputs['sanitized'].get(k)]
        for key in sorted(changed):
            views = {}
            for version in ['raw', 'sanitized']:
                cls = (WORK / 'context_verification' / rec['case'] / version / 'classes' / key).resolve()
                if not cls.exists():
                    raise RuntimeError('Different classfile inventory: ' + rec['case'])
                views[version] = {}
                for view, flags in [('code', ['-p', '-c', '-s', '-constants']), ('verbose', ['-p', '-v'])]:
                    r = command([JAVA_HOME / 'bin/javap', *flags, cls], cls.parent,
                        log=root / rec['case'] / (version + '-' + view + '.json'), timeout=30)
                    if r['returncode'] or r['timeout']:
                        raise RuntimeError('javap failed: ' + rec['case'])
                    views[version][view] = r['stdout']
            code_equal = re.sub(r'#\d+', '#CP', views['raw']['code']) == re.sub(r'#\d+', '#CP', views['sanitized']['code'])
            verbose_equal = normalize_verbose(views['raw']['verbose']) == normalize_verbose(views['sanitized']['verbose'])
            record = {'case': rec['case'], 'classfile': key,
                'declarations_instructions_and_constants_equal': code_equal,
                'verbose_equal_after_declared_normalization': verbose_equal,
                'raw_Deprecated_attribute_count': views['raw']['verbose'].count('Deprecated: true'),
                'sanitized_Deprecated_attribute_count': views['sanitized']['verbose'].count('Deprecated: true')}
            if not verbose_equal:
                delta = ''.join(difflib.unified_diff(normalize_verbose(views['raw']['verbose']).splitlines(True),
                    normalize_verbose(views['sanitized']['verbose']).splitlines(True)))
                (root / rec['case'] / 'unexplained-verbose.diff').write_text(delta)
            else:
                (root / rec['case'] / 'unexplained-verbose.diff').unlink(missing_ok=True)
            records.append(record)
            print(json.dumps(record), flush=True)
    report = {'checked_utc': utc(), 'exact_byte_identical_cases': original['identical_cases'],
        'total_cases': original['cases'], 'nonidentical_classfiles_inspected': len(records),
        'all_nonidentical_explained_by_diagnostics': all(
            r.get('declarations_instructions_and_constants_equal') and
            r.get('verbose_equal_after_declared_normalization') and
            r['raw_Deprecated_attribute_count'] > r['sanitized_Deprecated_attribute_count'] for r in records),
        'normalization': ['paths/timestamp/size/checksum headers', 'constant-pool reference indices',
            'Deprecated attribute markers and Utf8 name', 'attribute counts', 'javap column padding'],
        'limits': 'Code/constants view retains whitespace except CP indices. Verbose padding is normalized separately. Diagnostic compiler-output agreement is not formal semantic equivalence.',
        'records': records}
    write_json(root / 'metadata_explanation.json', report)
    print(json.dumps({k:v for k,v in report.items() if k != 'records'}, indent=2))


if __name__ == '__main__':
    inspect()
