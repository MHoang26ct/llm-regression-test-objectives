"""Generate exact-oracle JUnit suites and run PIT in an isolated project copy.

Only tests with validated requirement oracles AND passing original Java execution
are eligible. Each condition pools its repeats; this is descriptive pooled-suite
mutation testing, not an independent-repeat effect estimate. No handcrafted tests
are copied into the mutation project. No generated Java from the model is run.
"""
import argparse
import hashlib
import json
import shutil
import subprocess
from pathlib import Path
import xml.etree.ElementTree as ET

from execute_tests_v2 import generated_plan, build_bridge, execute_generated_suite
from run_experiment_v2 import CONDITIONS, atomic_json, strict_json

ROOT = Path(__file__).resolve().parent


def lit(value):
    if value is None:
        return 'null'
    if isinstance(value, str):
        return json.dumps(value, ensure_ascii=True)
    if isinstance(value, bool):
        return str(value).lower()
    if type(value) is int and not -(2**31) <= value < 2**31:
        return str(value)+'L' if -(2**63) <= value < 2**63 else repr(float(value))
    return repr(value)


HEADER = '''package org.research.testdesign.generated;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.research.testdesign.bridge.StructuredTestBridge;
import java.util.*;
public class Generated%sTest {
 static Object at(Object value, String... path) throws Exception {
   for (String key : path) {
     if (value == null) return null;
     if (value instanceof Map<?,?>) value = ((Map<?,?>)value).get(key);
     else if (value instanceof List<?>) value = ((List<?>)value).get(Integer.parseInt(key));
     else if (value.getClass().isRecord()) value = value.getClass().getMethod(key).invoke(value);
     else return null;
   }
   return value;
 }
 static void eq(Object expected, Object actual) {
   if (expected instanceof Number && actual instanceof Number)
     assertEquals(((Number)expected).doubleValue(), ((Number)actual).doubleValue(),
       Math.max(1e-8,1e-12*Math.max(Math.abs(((Number)expected).doubleValue()),Math.abs(((Number)actual).doubleValue()))));
   else assertEquals(expected, actual instanceof Enum<?> ? actual.toString() : actual);
 }
'''


def junit_method(unit, test, name):
    protocol = '\n'.join(generated_plan(unit, test)) + '\n'
    lines = [' @Test void ' + name + '() throws Exception {',
             ' Object actual = StructuredTestBridge.runProtocol(' + lit(protocol) + ');']
    n = int(unit[1:3])
    expected = test['expected_outcome']
    snapshots = expected if isinstance(expected, list) else [expected]
    for i, snapshot in enumerate(snapshots):
        prefix = ['trace', str(i)]
        if n <= 3:
            snapshot = {'exception': None if snapshot['status'] == 200 else 'IllegalArgumentException'}
        elif n > 9:
            snapshot = {'exception': None, **snapshot}
        for key, value in snapshot.items():
            if key == 'exception':
                path = prefix + ['exception']
            elif n <= 6:
                path = prefix + ['result', key]
            elif n <= 9:
                path = prefix + ['snapshot', {'state': 'currentState', 'failedAttempts': 'consecutiveFailedAttempts'}.get(key, key)]
            elif n == 10:
                path = prefix + (['result', key] if key in ('status', 'dispensedAmount') else
                                 ['snapshot', 'cardState' if key == 'state' else key])
                # No withdrawal result means zero dispensed, as defined by wire contract.
                if key == 'dispensedAmount':
                    expr = 'at(actual,' + ','.join(map(lit, prefix+['result', key])) + ')'
                    lines.append(' eq(' + lit(value) + ', ' + expr + ' == null ? 0 : ' + expr + ');')
                    continue
            else:
                if key in ('state', 'stock', 'availableSeats'):
                    path = prefix + ['snapshot', ('state' if n == 11 else 'status') if key == 'state' else key]
                else:
                    path = prefix + ['result', 'outcome' if n == 12 and key == 'status' else key]
            lines.append(' eq(' + lit(value) + ', at(actual,' + ','.join(map(lit, path)) + '));')
    return '\n'.join(lines + [' }'])


def prepare(run, output):
    import evaluate_v2 as ev
    run, output = Path(run), Path(output)
    manifest = strict_json((run/'manifest.json').read_text())
    output.mkdir(parents=True, exist_ok=False)
    project = output/'project'
    (project/'src').mkdir(parents=True)
    shutil.copytree(ROOT/'benchmark/src/main', project/'src/main')
    bridge = project/'src/test/java/org/research/testdesign/bridge'
    bridge.mkdir(parents=True)
    shutil.copy(ROOT/'benchmark/src/test/java/org/research/testdesign/bridge/StructuredTestBridge.java', bridge)
    shutil.copy(ROOT/'benchmark/pom.xml', project/'pom.xml')
    dest = project/'src/test/java/org/research/testdesign/generated'
    dest.mkdir(parents=True)
    methods = {c: [] for c in CONDITIONS}
    eligibility = []
    build_bridge()
    for job in manifest['schedule']:
        path = run/(job['job_id']+'.json')
        if not path.exists():
            continue
        data = strict_json(path.read_text())
        if data['status'] != 'ok':
            continue
        tests = data['parsed']['tests']
        rules = data.get('stage1', {}).get('parsed', {}).get('rules')
        quality = ev.evaluate_suite(job['unit'], [dict(t, rule_ids=[]) for t in tests])
        runtime = execute_generated_suite(job['unit'], tests, compile_java=False)
        eligible = []
        for index, test in enumerate(tests):
            valid = quality['results'][index]['valid'] and runtime['results'][index]['oracle_match'] is True
            eligible.append(bool(valid))
            if valid:
                methods[job['condition']].append(junit_method(job['unit'], test, job['job_id'].replace('-', '_')+'_'+str(index)))
        eligibility.append(dict(job, generated=len(tests), eligible=sum(eligible), eligibility=eligible))
    for condition, rows in methods.items():
        if rows:
            (dest/f'Generated{condition}Test.java').write_text(HEADER % condition + '\n'.join(rows) + '\n}\n')
    artifacts = {str(p.relative_to(project)): hashlib.sha256(p.read_bytes()).hexdigest()
                 for p in project.rglob('*') if p.is_file()}
    atomic_json(output/'manifest.json', {'run':str(run), 'pooling':'all eligible repeats per condition',
                'harness_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
                'generation_snapshot_harness_sha256':manifest.get('source_sha256',{}).get('mutation_v2.py'),
                'selection':'validated oracle and passing original; invalid outputs retained in quality metrics',
                'eligible_tests':{c:len(v) for c,v in methods.items()}, 'eligibility':eligibility,
                'source_sha256':artifacts, 'status':'prepared'})
    return project, methods


def mutation_rows(xml):
    result = []
    for item in ET.parse(xml).getroot().findall('mutation'):
        identity = {k:item.findtext(k) for k in ('mutatedClass','mutatedMethod','methodDescription','lineNumber','mutator','description')}
        identity['indexes'] = [x.text for x in item.findall('./indexes/index')]
        identity['blocks'] = [x.text for x in item.findall('./blocks/block')]
        key = hashlib.sha256(json.dumps(identity, sort_keys=True).encode()).hexdigest()
        result.append({'id':key, **identity, 'status':item.get('status')})
    return result


def clock_dependent(row):
    """Uniform sensitivity exclusion fixed from calibration, not arm outcomes."""
    return (row['mutatedClass']=='org.research.testdesign.epbva.PetAgeValidator'
            and row['mutatedMethod']=='validateBirthDate' and row['lineNumber']=='13'
            and row['mutator'].endswith('.NegateConditionalsMutator'))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run', type=Path)
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--execute', action='store_true', help='Compile and run PIT; otherwise prepare only')
    args = parser.parse_args()
    project, methods = prepare(args.run, args.output)
    if not args.execute:
        return
    command = ['mvn','-q','test']
    completed = subprocess.run(command, cwd=project, capture_output=True, text=True, timeout=180)
    (args.output/'reference-test.log').write_text(completed.stdout+completed.stderr)
    if completed.returncode:
        raise RuntimeError('Generated original-program JUnit tests failed; PIT not run')
    reports = {}
    for condition, tests in methods.items():
        if not tests:
            reports[condition] = {'status':'no_eligible_tests'}
            continue
        report = (args.output/condition).resolve()
        command = ['mvn','-q','org.pitest:pitest-maven:mutationCoverage',
                   '-DtargetTests=org.research.testdesign.generated.Generated'+condition+'Test',
                   '-DtargetClasses=org.research.testdesign.epbva.*,org.research.testdesign.dtt.*,org.research.testdesign.stt.*,org.research.testdesign.hybrid.*',
                   '-DoutputFormats=XML,HTML','-DtimestampedReports=false','-Dthreads=2', '-DreportsDirectory='+str(report)]
        completed = subprocess.run(command, cwd=project, capture_output=True, text=True, timeout=600)
        (args.output/(condition+'.log')).write_text(completed.stdout+completed.stderr)
        if completed.returncode or not (report/'mutations.xml').exists():
            reports[condition] = {'status':'pit_failed','exit_code':completed.returncode}
            continue
        rows = mutation_rows(report/'mutations.xml')
        killed = sum(row['status']=='KILLED' for row in rows)
        stable = [row for row in rows if not clock_dependent(row)]
        stable_killed = sum(row['status']=='KILLED' for row in stable)
        reports[condition] = {'status':'ok','total':len(rows),'killed':killed,'mutations':rows,
                              'score':killed/len(rows) if rows else None,
                              'clock_stable':{'total':len(stable),'killed':stable_killed,
                                  'score':stable_killed/len(stable) if stable else None,
                                  'excluded_ids':[row['id'] for row in rows if clock_dependent(row)]}}
    sets = [set(row['id'] for row in r['mutations']) for r in reports.values() if r['status']=='ok']
    matched = len(sets)==4 and all(s==sets[0] for s in sets[1:])
    exclusions=[r['clock_stable']['excluded_ids'] for r in reports.values() if r['status']=='ok']
    stable_verified=matched and all(len(e)==1 and e==exclusions[0] for e in exclusions)
    atomic_json(args.output/'results.json', {'pooling':'descriptive pooled-suite across repeats, not inferential replicates',
                'common_mutant_set_verified':matched,'clock_stable_subset_verified':stable_verified,
                'clock_exclusion_reason':'A calibration mutant replaces explicit referenceDate with LocalDate.now(); status changed at midnight. Raw scores retained; same clock-dependent branch excluded only in labeled subset.',
                'reports':reports})
    print(json.dumps({c:{k:v for k,v in r.items() if k!='mutations'} for c,r in reports.items()},indent=2))


if __name__ == '__main__':
    main()
