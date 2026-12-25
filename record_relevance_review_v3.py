"""Persist explicit assistant review decisions after reading suites, repairs and traces.

This is a record of an unblinded manual assistant review, not a relevance classifier
and not independent human adjudication. Existing decisions are never replaced.
"""
import json

from v3_common import RESULTS, sha256, utc, write_json


REVIEWS = {
    'Math-97-r0-B2': (
        'solve(2,4) for x-2 and solve(0,1) for the zero function throw the bracketing exception on buggy.',
        'Both have an exact endpoint root, so the endpoint product is zero. The sole repaired region changes the >=0 rejection to distinguish positive, negative and zero products and returns an endpoint for zero. The two recorded exception messages give exactly those endpoint values. The unchanged root assertions pass on fixed.'),
    'Math-97-r1-B2': (
        'BrentSolver rejects exact roots at min=0 for x and max=5 for x-5 with IllegalArgumentException.',
        'The repaired zero-product branch returns min or max when its function value is zero; buggy rejects sign>=0 before returning a root. Both failing methods and messages exercise this exact boundary. Other suite methods remain unchanged.'),
    'Math-70-r0-B2': (
        'The four-argument solve(f,0,10,5) call throws NullPointerException instead of returning the root of x-5.',
        'The repair passes the supplied f into solve(f,min,max). Buggy calls solve(min,max), which uses the unset inherited function of a default-constructed solver. The trace follows those overloads to f.value at line88. This is the repaired delegation defect, not linkage or runtime-environment failure.'),
    'Math-70-r1-I': (
        'testInitialGuess calls solve(f,0,4,1) for x-2 and receives NullPointerException on buggy.',
        'The changed overload must forward f, but buggy delegates through the deprecated overload using the unset instance function. The trace includes the changed method at line72, the legacy delegate at line66 and f.value at line88. The fixed call returns2 within the unchanged1e-6 assertion tolerance.'),
    'Lang-28-r0-B2': (
        'Unescaping &#x1D11E; writes one UTF-16 character on buggy where the assertion expects two.',
        '0x1D11E exceeds0xFFFF. The entire repair replaces the single Writer.write(int) behavior for this range with Character.toChars and two writes. The observed output-length mismatch directly distinguishes the added surrogate-pair branch. This accepts only the checked length behavior, not a claim that all supplementary code points were verified.'),
    'Lang-62-r1-I': (
        'Entities.XML.unescape(&#65536;) produces NUL on buggy rather than retaining the original entity text.',
        'The String-returning unescape repair sets values above0xFFFF to-1, causing literal entity preservation. Without the guard, the cast of65536 to char yields NUL. The unchanged assertion and comparison message exercise precisely this numeric boundary; no transfer failure is involved.'),
    'Lang-52-r0-B2': (
        'escapeJavaScript(/) returns an unescaped slash on buggy instead of backslash plus slash.',
        'The sole repair adds the slash case to the shared escapeJavaStyleString worker. The failing escapeJavaScript assertion uses that worker and exactly the added character branch. This is direct historical changed behavior.'),
    'Lang-52-r1-B2': (
        'testEscapeSlash expects backslash plus slash from escapeJava(/), but buggy returns slash.',
        'escapeJava and escapeJavaScript both call the same repaired worker. Its new slash case is unconditional with respect to the single-quote flag, so this escapeJava call directly observes the focal patch. Acceptance concerns the recorded fixed/buggy behavioral change, not an independently validated Java-language escaping specification.'),
    'Lang-52-r1-I': (
        'testEscapeJavaForwardSlash expects backslash plus slash from escapeJava(/), but buggy returns slash.',
        'The fixed shared worker adds an unconditional slash escape and is used by escapeJava with escapeSingleQuote=false. The missing case in buggy explains the exact comparison failure. This measures historical repair behavior and does not establish an external language specification.'),
    'Lang-19-r0-B2': (
        'NumericEntityUnescaper throws StringIndexOutOfBoundsException for &#65, &# and &#x on buggy.',
        'The repair strengthens the short-input condition, returns for an empty hex payload and bounds the numeric scan by input length, with optional-semicolon accounting. The three failing calls hit those same repaired boundaries; their traces point to the old payload access or unbounded scan. The fixed assertions require A/four consumed characters or zero consumption as appropriate.'),
    'Cli-5-r0-I': (
        'stripLeadingHyphens(null) throws NullPointerException on buggy instead of returning null.',
        'The complete repair is a leading null guard returning null in this exact helper. The unchanged assertNull call and trace at the first startsWith directly exercise that guard.'),
    'Cli-5-r1-B2': (
        'The null case inside testStripLeadingHyphens throws NullPointerException on buggy.',
        'The focal helper gains only a null-input return. Earlier non-null assertions pass, and the trace at Util.stripLeadingHyphens line36 is the unguarded startsWith on the supplied null. This is precisely the repaired boundary.'),
    'Cli-3-r0-I': (
        'createNumber returns Integer for123 and Float for12.3 on buggy rather than Long and Double.',
        'The focal repair replaces NumberUtils.createNumber with Long.valueOf or Double.valueOf depending on the decimal point. Both failing type-sensitive object-equality assertions directly distinguish those repaired branches, rather than numeric-value accuracy or environment behavior.'),
    'Cli-3-r0-B2': (
        'createValue(123,NUMBER_VALUE) returns Integer on buggy where the assertion expects Long.',
        'createValue delegates NUMBER_VALUE to createNumber. The focal change replaces the generic integer parser with Long.valueOf. The observed first type-sensitive equality failure therefore follows the same repaired delegation as the previously reviewed repetition1 candidate.'),
}


def record():
    root = RESULTS / 'main'
    target = root / 'relevance_audit.json'
    audit = json.loads(target.read_text())
    existing = {e['job_id']: e for e in audit['entries']}
    added = []
    for job_id, (behavior, rationale) in REVIEWS.items():
        if job_id in existing:
            continue
        pack = root / 'audit_evidence' / job_id
        evidence = json.loads((pack / 'evidence.json').read_text())
        evaluation = json.loads((root / 'jobs' / job_id / 'evaluation/evaluation.json').read_text())
        assert evaluation['classification'] == 'candidate_detection'
        assert sha256(root / 'jobs' / job_id / 'GeneratedRegressionTest.java') == evidence['suite_sha256']
        assert sha256(pack / 'repair.diff') == evidence['repair_sha256']
        assert len(evaluation['fixed']) == len(evaluation['buggy']) == 3
        assert all(r['junit']['failure_count'] == 0 and r['junit']['run_count'] > 0
                   and r['returncode'] == 0 and not r['timeout'] for r in evaluation['fixed'])
        signatures = [sorted((f['test'], f['exception'], str(f['message'])) for f in r['junit']['failures'])
                      for r in evaluation['buggy']]
        assert signatures[0] and signatures[0] == signatures[1] == signatures[2]
        assert all(r['returncode'] == 0 and not r['timeout'] for r in evaluation['buggy'])
        entry = {k: evidence[k] for k in ['job_id', 'suite_sha256', 'fixed_source_sha256',
                                         'buggy_source_sha256', 'repair_sha256']}
        entry.update(decision='accept', failing_behavior=behavior,
                     rationale=rationale + ' All three saved fixed runs pass and all three buggy signatures agree. '
                     'The suite was reviewed unchanged; no new execution or generation was performed.',
                     reviewed_date_utc=utc()[:10])
        audit['entries'].append(entry)
        added.append(job_id)
    write_json(target, audit)
    print(json.dumps({'added': added, 'total_reviewed': len(audit['entries'])}, indent=2))


if __name__ == '__main__':
    record()
