"""Real dual-revision controls, separated permanently from LLM study outputs."""
import json
from evaluate_v3 import evaluate
from v3_common import RESULTS, utc, write_json


def main():
    case = json.loads((RESULTS / 'preflight/Lang-17/result.json').read_text())
    prefix = ('package org.apache.commons.lang3.text.translate;\n'
              'import org.junit.Test;\nimport static org.junit.Assert.*;\n'
              'public class GeneratedRegressionTest {\n')
    # Positive control adapted from Apache Commons Lang's maintainer testLang720.
    # This harness validation is never included in prompts or reported as LLM work.
    controls = {
        'known_trigger': (prefix + '@Test public void checkSupplementaryCharacter() {\n'
            'String input = new StringBuilder("\\ud842\\udfb7").append("A").toString();\n'
            'assertEquals(input, org.apache.commons.lang3.StringEscapeUtils.escapeXml(input));\n}}\n',
            'candidate_detection'),
        'passing_negative': (prefix + '@Test public void ascii() {\n'
            'assertEquals("abc", org.apache.commons.lang3.StringEscapeUtils.escapeXml("abc"));\n}}\n',
            'stable_no_detection'),
        'fixed_failure': (prefix + '@Test public void wrongOracle() { assertEquals(1, 2); }\n}\n',
                          'fixed_failing'),
        'compile_failure': (prefix + '@Test public void broken() { doesNotExist(); }\n}\n',
                            'compile_failure_fixed'),
        'credential_read_denied': (prefix + '@Test public void blockedRead() throws Exception {\n'
            'java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("/Users/mhoang26ct/.config/testing-paper/gemini.key"));\n}}\n',
            'fixed_failing'),
    }
    results = []
    for label, (source, expected) in controls.items():
        dest = RESULTS / 'harness_validation' / label
        dest.mkdir(parents=True, exist_ok=True)
        (dest / 'GeneratedRegressionTest.java').write_text(source)
        ev = evaluate(case, source, dest)
        results.append({'control': label, 'expected': expected,
                        'actual': ev['classification'], 'pass': ev['classification'] == expected})
        print(label, ev['classification'], 'expected', expected, flush=True)
    report = {'checked_utc': utc(), 'controls': results, 'all_pass': all(r['pass'] for r in results)}
    write_json(RESULTS / 'harness_validation/summary.json', report)
    if not report['all_pass']:
        raise SystemExit('Harness validation failed; no generation is permitted')


if __name__ == '__main__':
    main()
