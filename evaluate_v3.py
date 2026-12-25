"""Run a generated JUnit suite alone on each revision, with OS confinement.

Classification is automatic and conservative. Stable behavioural differences
remain candidate detections until a separate relevance-adjudication record exists.
"""
import argparse
import json
import os
import re
import shutil
import xml.etree.ElementTree as ET
from pathlib import Path

from v3_common import ROOT, RESULTS, TOOLS, WORK, JAVA_HOME, command, sha256, utc, write_json

RUNNER = ROOT / 'v3_junit_runner.java'
JUNIT = TOOLS / 'defects4j/framework/projects/lib/junit-4.12-hamcrest-1.3.jar'
INFRA_EXCEPTIONS = ('java.lang.NoClassDefFoundError', 'java.lang.ClassNotFoundException',
                    'java.lang.NoSuchMethodError', 'java.lang.NoSuchFieldError',
                    'java.lang.UnsupportedClassVersionError', 'java.lang.LinkageError',
                    'java.lang.ExceptionInInitializerError', 'java.lang.SecurityException',
                    'org.junit.runners.model.InvalidTestClassError')


def profile(work, readable):
    """Deny user data, other temporary jobs, network, writes and child shells.

    macOS needs system runtime reads beyond the JDK directory. This is native
    process confinement, not a VM or a claim of complete filesystem isolation.
    """
    def q(p):
        return json.dumps(str(Path(p).resolve()))
    rules = ['(version 1)', '(allow default)', '(deny network*)',
             '(deny process-exec)',
             '(allow process-exec (subpath ' + q(JAVA_HOME / 'bin') + '))',
             '(deny file-read* (subpath "/Users") (subpath "/private/var/folders")'
             ' (subpath "/private/tmp"))',
             '(deny file-write* (subpath "/"))',
             '(allow file-write* (literal "/dev/null"))',
             '(allow file-read* (subpath ' + q(JAVA_HOME) + '))',
             '(allow file-read* file-write* (subpath ' + q(work) + '))']
    for p in readable:
        p = Path(p).resolve()
        rules.append('(allow file-read* (' + ('subpath' if p.is_dir() else 'literal') + ' ' + q(p) + '))')
    # JVM canonical-path checks stat parent directories before opening classes.
    # Metadata access does not permit reading their file contents.
    rules.append('(allow file-read-metadata)')
    return '\n'.join(rules)


def clean_env(work):
    return {'PATH': str(JAVA_HOME / 'bin') + ':/usr/bin:/bin',
            'JAVA_HOME': str(JAVA_HOME), 'TZ': 'America/Los_Angeles',
            'LANG': 'en_US.UTF-8', 'HOME': str(work), 'TMPDIR': str(work)}


def sandbox(args, work, readable, log, timeout):
    if not Path('/usr/bin/sandbox-exec').is_file():
        raise RuntimeError('OS confinement unavailable; refusing to execute generated code')
    policy = work / 'sandbox.sb'
    policy.write_text(profile(work, readable))
    args = [str(Path(args[0]).resolve()), *args[1:]]
    return command(['/usr/bin/sandbox-exec', '-f', policy, *args], cwd=work,
                   log=log, timeout=timeout, env=clean_env(work))


def production_classpath(case, revision):
    checkout = Path(case['checkouts'][revision])
    tests = (checkout / case[revision]['dir.bin.tests']).resolve()
    classes = (checkout / case[revision]['dir.bin.classes']).resolve()
    paths = [classes, JUNIT.resolve()]
    for raw in case[revision]['cp.compile'].split(os.pathsep):
        p = Path(raw)
        p = (p if p.is_absolute() else checkout / p).resolve()
        if not p.exists() or p == tests or tests in p.parents:
            continue
        if p == checkout:
            raise RuntimeError('Broad checkout root in classpath could expose maintainer tests')
        if p not in paths:
            paths.append(p)
    # No developer test output/source directory is on this runtime classpath.
    return paths


def result_from_stdout(text):
    lines = [s[len('V3_RESULT='):] for s in text.splitlines() if s.startswith('V3_RESULT=')]
    if len(lines) != 1:
        return None
    try:
        r = json.loads(lines[0])
        if type(r['run_count']) is not int or type(r['failure_count']) is not int:
            return None
        if not isinstance(r['failures'], list) or len(r['failures']) != r['failure_count']:
            return None
        return r
    except (ValueError, KeyError, TypeError):
        return None


def classify(fixed, buggy):
    all_runs = fixed + buggy
    if any(r.get('timeout') for r in all_runs):
        return 'runtime_timeout'
    if any(r.get('returncode') != 0 or r.get('junit') is None for r in all_runs):
        return 'runtime_environment_failure'
    if any(r['junit']['run_count'] < 1 for r in all_runs):
        return 'empty_suite'
    if any(len({(r['junit']['run_count'], r['junit'].get('ignore_count', 0)) for r in group}) != 1
           for group in [fixed, buggy]):
        return 'flaky'
    fixed_fail = [r['junit']['failure_count'] for r in fixed]
    if any(fixed_fail):
        return 'fixed_failing' if all(fixed_fail) else 'flaky'
    signatures = []
    for r in buggy:
        fs = r['junit']['failures']
        if any(f['exception'] in INFRA_EXCEPTIONS or f['test'].startswith('initializationError') for f in fs):
            return 'transfer_or_environment_failure'
        signatures.append(sorted((f['test'], f['exception'], f.get('message')) for f in fs))
    if any(s != signatures[0] for s in signatures[1:]):
        return 'flaky'
    return 'candidate_detection' if signatures[0] else 'stable_no_detection'


def measure_coverage(case, work, bins, paths, destination):
    """A separate instrumented fixed run; never part of the primary endpoint."""
    agent = (TOOLS / 'jacoco/agent.jar').resolve()
    cli = (TOOLS / 'jacoco/cli.jar').resolve()
    data = work / 'coverage.exec'
    xml = work / 'coverage.xml'
    cp = os.pathsep.join(str(p) for p in [bins, *paths])
    r = sandbox([JAVA_HOME / 'bin/java', '-Xmx512m', '-Djava.awt.headless=true',
        '-Duser.timezone=America/Los_Angeles',
        '-javaagent:' + str(agent) + '=destfile=' + str(data) + ',append=false,includes=' + case['focal_class'] + '*',
        '-cp', cp, 'V3JUnitRunner', case['package'] + '.GeneratedRegressionTest'],
        work, [*paths, agent], destination / 'coverage-run.json', 30)
    parsed = result_from_stdout(r['stdout'])
    if r['returncode'] or r['timeout'] or not parsed or parsed['failure_count'] or not data.exists():
        return {'status': 'instrumented_run_failure'}
    classes = (Path(case['checkouts']['f']) / case['f']['dir.bin.classes']).resolve()
    focal = classes / (case['focal_class'].replace('.', '/') + '.class')
    classfiles = [focal, *focal.parent.glob(focal.stem + '$*.class')]
    args = [JAVA_HOME / 'bin/java', '-Xmx512m', '-jar', cli, 'report', data, '--xml', xml]
    for path in classfiles:
        args.extend(['--classfiles', path])
    r = sandbox(args, work, [*paths, cli], destination / 'coverage-report.json', 60)
    if r['returncode'] or r['timeout'] or not xml.exists():
        return {'status': 'report_failure'}
    shutil.copy2(xml, destination / 'coverage.xml')
    report = ET.parse(xml)
    counters = {node.attrib['type']: {k: int(node.attrib[k]) for k in ['missed', 'covered']}
                for node in report.getroot().findall('counter')}
    return {'status': 'ok', 'tool': 'JaCoCo 0.8.13', 'scope': 'focal class and nested classes',
            'counters': counters, 'classfiles': [str(p) for p in classfiles]}


def evaluate(case, source, destination, repeats=3):
    destination = Path(destination)
    destination.mkdir(parents=True, exist_ok=True)
    output = {'case': case['case'], 'suite_sha256': sha256(source),
              'started_utc': utc(), 'stability_repeats': repeats,
              'classification': 'started', 'fixed': [], 'buggy': []}
    # Class/package checks are structural, not a source repair.
    package = re.search(r'^\s*package\s+([\w.]+)\s*;', source, flags=re.M)
    if not package or package.group(1) != case['package'] or not re.search(r'public\s+class\s+GeneratedRegressionTest\b', source):
        output['classification'] = 'artifact_structure_error'
        write_json(destination / 'evaluation.json', output)
        return output
    for revision, label in [('f', 'fixed'), ('b', 'buggy')]:
        work = (WORK / 'evaluations' / sha256(str(destination.resolve()))[:20] / revision).resolve()
        work.mkdir(parents=True, exist_ok=True)
        test = work / 'GeneratedRegressionTest.java'
        test.write_text(source)
        runner = work / RUNNER.name
        shutil.copy2(RUNNER, runner)
        bins = work / 'classes'
        bins.mkdir(exist_ok=True)
        paths = production_classpath(case, revision)
        cp = os.pathsep.join(str(x) for x in paths)
        output[label + '_classpath'] = [str(x) for x in paths]
        r = sandbox([JAVA_HOME / 'bin/javac', '-J-Xmx512m', '-proc:none',
                     '-encoding', 'UTF-8', '-cp', cp, '-d', bins, test, runner],
                    work, paths, destination / ('compile-' + revision + '.json'), 60)
        if r['returncode'] or r['timeout']:
            output.update(classification='compile_failure_' + label, finished_utc=utc())
            write_json(destination / 'evaluation.json', output)
            return output
        for n in range(repeats):
            r = sandbox([JAVA_HOME / 'bin/java', '-Xmx512m', '-Djava.awt.headless=true',
                         '-Duser.timezone=America/Los_Angeles', '-Djava.io.tmpdir=' + str(work),
                         '-cp', str(bins) + os.pathsep + cp, 'V3JUnitRunner',
                         case['package'] + '.GeneratedRegressionTest'],
                        work, paths, destination / f'run-{revision}-{n}.json', 30)
            parsed = result_from_stdout(r['stdout'])
            output[label].append({'returncode': r['returncode'], 'timeout': r['timeout'],
                                  'duration_seconds': r['duration_seconds'], 'junit': parsed})
    output['classification'] = classify(output['fixed'], output['buggy'])
    if output['classification'] in ('candidate_detection', 'stable_no_detection'):
        fixed_work = (WORK / 'evaluations' / sha256(str(destination.resolve()))[:20] / 'f').resolve()
        output['coverage'] = measure_coverage(case, fixed_work, fixed_work / 'classes',
                                               production_classpath(case, 'f'), destination)
    output['finished_utc'] = utc()
    write_json(destination / 'evaluation.json', output)
    return output


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--case', required=True)
    p.add_argument('--source', required=True)
    p.add_argument('--output', required=True)
    args = p.parse_args()
    case = json.loads((RESULTS / 'preflight' / args.case / 'result.json').read_text())
    print(json.dumps(evaluate(case, Path(args.source).read_text(), Path(args.output)), indent=2))
