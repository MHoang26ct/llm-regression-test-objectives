"""Fresh-budget Gemini experiment; dry-run by default, immutable phase schedule.

No repair, output selection, model fallback, evaluation feedback or hidden tests
enter generation. Cost units are input tokens + 6 * output/thinking tokens.
"""
import argparse
import fcntl
import json
import math
import os
import re
import time
from pathlib import Path
from urllib.error import HTTPError, URLError
from urllib.request import Request, urlopen

from v3_common import ROOT, RESULTS, sha256, utc, write_json

KEY_PATH = Path.home() / '.config/testing-paper/gemini.key'
MODEL = 'gemini-3.1-flash-lite'
CODE_SCHEMA = {'type': 'object', 'additionalProperties': False,
               'required': ['java_source'], 'properties': {'java_source': {'type': 'string'}}}
PLAN_SCHEMA = {'type': 'object', 'additionalProperties': False, 'required': ['rules'],
               'properties': {'rules': {'type': 'array', 'minItems': 1, 'maxItems': 12,
                   'items': {'type': 'object', 'additionalProperties': False,
                       'required': ['id', 'goal', 'inputs', 'oracle'],
                       'properties': {k: {'type': 'string'} for k in ['id', 'goal', 'inputs', 'oracle']}}}}}
CONFIG = {'model': MODEL, 'temperature': 0.7, 'thinking_level': 'minimal',
          'job_cost_units': 60000, 'output_token_weight': 6,
          'plan_max_output_tokens': 1200, 'max_test_methods': 12,
          'transport_retries': 2, 'min_generation_interval_seconds': 6.5,
          'stage_timeout_seconds': 120, 'job_generation_timeout_seconds': 360,
          'max_generation_attempts': 450, 'max_reserved_cost_units': 20000000,
          'global_paid_equivalent_usd_ceiling': 5.0,
          'input_usd_per_million': 0.25, 'output_usd_per_million': 1.50,
          'pricing_source': 'https://ai.google.dev/gemini-api/docs/pricing',
          'pricing_checked_date': '2026-11-27', 'stability_repeats': 3}


def validate_plan(value):
    if not isinstance(value, dict) or set(value) != {'rules'}:
        raise ValueError('plan_structure_error')
    rules = value['rules']
    if not isinstance(rules, list) or not 1 <= len(rules) <= 12:
        raise ValueError('plan_rule_count_error')
    ids = []
    for rule in rules:
        if not isinstance(rule, dict) or set(rule) != {'id', 'goal', 'inputs', 'oracle'}:
            raise ValueError('plan_rule_structure_error')
        if any(not isinstance(v, str) or not v.strip() for v in rule.values()):
            raise ValueError('plan_empty_field')
        if not re.fullmatch(r'R[1-9][0-9]*', rule['id']):
            raise ValueError('plan_rule_id_error')
        ids.append(rule['id'])
    if len(ids) != len(set(ids)):
        raise ValueError('plan_duplicate_id')
    return value


def sanitize_java_context(source):
    """Remove every comment uniformly, preserving string and character literals.

    Introduced after development and before main: some public source comments
    disclose tracker IDs and explicit repair locations. Do not selectively expose
    these hints. All executable tokens and declaration order are retained.
    """
    token = re.compile(r'"(?:\\.|[^"\\])*"|\'(?:\\.|[^\'\\])*\'|//[^\r\n]*|/\*[\s\S]*?\*/')
    cleaned = token.sub(lambda m: '\n' if m.group().startswith(('//', '/*')) else m.group(), source)
    return '\n'.join(line.rstrip() for line in cleaned.splitlines() if line.strip()) + '\n'


def context(case):
    source = (RESULTS / 'preflight' / case['case'] / 'focal.java').read_text()
    if sha256(source) != case['source_sha256']:
        raise RuntimeError('Fixed source changed after selection')
    source = sanitize_java_context(source)
    if case.get('generation_context_sha256') and sha256(source) != case['generation_context_sha256']:
        raise RuntimeError('Sanitized generation context changed after selection')
    return (f'Focal production class: {case["focal_class"]}\n'
            'The following is the complete production class with comments removed uniformly.\n'
            '<source>\n' + source + '\n</source>\n'
            'Available environment: Java 11; JUnit 4.12 and Hamcrest 1.3; '
            'compiled production classes and production dependencies. '
            'You have no existing tests, version history, issue reports or external tools.\n')


def prompt(case, stage, plan=None):
    base = context(case)
    techniques = ('Consider applicable equivalence partitions, boundary values, '
                  'decision combinations, and state transitions. Derive expected results '
                  'from the supplied code. ')
    if stage == 'plan':
        return base + techniques + ('Produce at most 12 concrete test objectives, each with '
            'a unique R1/R2/... id, goal, specific inputs, and oracle. '
            'Prioritize observable behavior of this class. Return only the requested JSON. '
            'Do not produce Java code.\nSchema: ' + json.dumps(PLAN_SCHEMA))
    instruction = (techniques + 'Generate one self-contained JUnit 4 regression test class '
        'with at most 12 @Test methods. Use deterministic inputs and meaningful assertions. '
        'Test the focal production class; do not reproduce its implementation in test helpers. '
        'Do not access files, network, system properties, environment variables, processes, '
        'reflection, class loaders, clocks, random values or existing tests. '
        'Do not use mocks or additional libraries. Tests must pass for the supplied source. '
        f'Declare package {case["package"]}; and public class GeneratedRegressionTest. '
        'Use org.junit.Test and org.junit.Assert. Return JSON with exactly java_source, '
        'containing the full compilable source with imports and no Markdown fences.\n')
    if plan is not None:
        instruction += ('Implement the supplied objectives, reconcile redundant cases, '
                        'and cite rule IDs in Java comments by the corresponding tests. '
                        'Use only these rule IDs.\nCandidate plan:\n' + json.dumps(plan) + '\n')
    else:
        instruction += 'Generate the test suite directly in this response.\n'
    return base + instruction


def strict_json(text):
    def pairs(values):
        obj = {}
        for k, v in values:
            if k in obj:
                raise ValueError('duplicate_json_key')
            obj[k] = v
        return obj
    return json.loads(text, object_pairs_hook=pairs,
                      parse_constant=lambda x: (_ for _ in ()).throw(ValueError(x)))


class Client:
    def __init__(self, key, config=None):
        self.key = key
        self.config = config or CONFIG
        self.ledger_path = RESULTS / 'request_budget.json'
        self.last_generation = 0.0
        self.service_failures = 0
        self.circuit = None

    def request(self, action, data, timeout=120):
        req = Request('https://generativelanguage.googleapis.com/v1beta/models/' +
                      self.config['model'] + ':' + action,
                      data=json.dumps(data).encode(),
                      headers={'Content-Type': 'application/json', 'x-goog-api-key': self.key})
        try:
            with urlopen(req, timeout=timeout) as res:
                return {'http_status': res.status, 'body': strict_json(res.read().decode())}
        except HTTPError as e:
            return {'http_status': e.code,
                    'body': e.read().decode(errors='replace').replace(self.key, '[REDACTED]'),
                    'retry_after': e.headers.get('Retry-After')}
        except (URLError, TimeoutError, OSError, ValueError) as e:
            return {'network_error': type(e).__name__}

    def reserve(self, units):
        self.ledger_path.parent.mkdir(parents=True, exist_ok=True)
        with self.ledger_path.open('a+') as stream:
            fcntl.flock(stream.fileno(), fcntl.LOCK_EX)
            stream.seek(0)
            text = stream.read()
            ledger = json.loads(text) if text else {
                'created_utc': utc(), 'scope': 'fresh V3 only; excludes historical V2 ledger',
                'authorization': 'User requested running the V3 experiments; numeric limits are conservative operator-selected caps, not a user-quoted amount.',
                'max_generation_attempts': self.config['max_generation_attempts'],
                'max_reserved_cost_units': self.config['max_reserved_cost_units'],
                'generation_attempts': 0, 'reserved_cost_units': 0}
            if ledger['generation_attempts'] >= ledger['max_generation_attempts'] or ledger['reserved_cost_units'] + units > ledger['max_reserved_cost_units']:
                raise RuntimeError('global_budget_exhausted')
            ledger['generation_attempts'] += 1
            ledger['reserved_cost_units'] += units
            number = ledger['generation_attempts']
            stream.seek(0)
            stream.truncate()
            json.dump(ledger, stream, indent=2)
            stream.flush()
            os.fsync(stream.fileno())
            return number

    def call(self, text, schema, dest, remaining_units, stage, deadline):
        if self.circuit:
            return {'status': self.circuit, 'charged_units': 0}
        dest.mkdir(parents=True, exist_ok=True)
        cfg = self.config
        base = {'contents': [{'role': 'user', 'parts': [{'text': text}]}],
                'generationConfig': {'temperature': cfg['temperature'],
                    'thinkingConfig': {'thinkingLevel': cfg['thinking_level']},
                    'responseMimeType': 'application/json', 'responseJsonSchema': schema}}
        (dest / 'prompt.txt').write_text(text)
        write_json(dest / 'request_base.json', base)
        count = self.request('countTokens', {'generateContentRequest': dict(base, model='models/' + cfg['model'])}, 30)
        write_json(dest / 'token_count.json', count)
        if count.get('http_status') != 200:
            return {'status': 'token_count_failure', 'charged_units': 0}
        input_tokens = count['body']['totalTokens']
        charged = 0
        for retry in range(cfg['transport_retries'] + 1):
            if self.circuit:
                return {'status': self.circuit, 'charged_units': charged}
            # Conservatively allow 256 extra prompt tokens for provider framing.
            max_output = math.floor((remaining_units - charged - input_tokens - 256) / cfg['output_token_weight'])
            if stage == 'plan':
                max_output = min(max_output, cfg['plan_max_output_tokens'])
            if max_output < 128 or time.monotonic() >= deadline:
                return {'status': 'job_budget_exhausted', 'charged_units': charged}
            worst = input_tokens + 256 + cfg['output_token_weight'] * max_output
            try:
                number = self.reserve(worst)
            except RuntimeError:
                return {'status': 'global_budget_exhausted', 'charged_units': charged}
            delay = cfg['min_generation_interval_seconds'] - (time.monotonic() - self.last_generation)
            if delay > 0:
                time.sleep(delay)
            payload = json.loads(json.dumps(base))
            payload['generationConfig']['maxOutputTokens'] = max_output
            record = {'attempt': number, 'stage': stage, 'retry': retry,
                      'started_utc': utc(), 'input_token_estimate': input_tokens,
                      'max_output_tokens': max_output, 'reserved_cost_units': worst,
                      'request_sha256': sha256(json.dumps(payload, sort_keys=True)), 'status': 'started'}
            path = dest / f'attempt-{retry}.json'
            write_json(path, record)
            self.last_generation = time.monotonic()
            start = time.monotonic()
            res = self.request('generateContent', payload,
                min(cfg['stage_timeout_seconds'], max(1, deadline - time.monotonic())))
            record.update(response=res, latency_seconds=time.monotonic() - start, finished_utc=utc())
            status = res.get('http_status')
            if status != 200:
                # Unknown server consumption is charged at its reserved maximum;
                # explicit HTTP quota/config rejections are charged no tokens.
                units = 0 if status in (400, 401, 403, 404, 429) else worst
                charged += units
                retryable = status in (408, 429, 500, 502, 503, 504) or 'network_error' in res
                record.update(status='api_or_network_failure', charged_units=units)
                if status in (400, 401, 403, 404):
                    self.circuit = 'configuration_circuit_open'
                self.service_failures = self.service_failures + 1 if retryable else 0
                if self.service_failures >= 6:
                    self.circuit = 'service_circuit_open'
                write_json(path, record)
                if retryable and not self.circuit and retry < cfg['transport_retries']:
                    wait = 15 * (retry + 1)
                    try:
                        wait = max(wait, float(res.get('retry_after') or 0))
                    except ValueError:
                        pass
                    if wait <= 60 and time.monotonic() + wait < deadline:
                        time.sleep(wait)
                        continue
                return {'status': record['status'], 'charged_units': charged}
            self.service_failures = 0
            body = res['body']
            usage = body.get('usageMetadata', {})
            if 'promptTokenCount' not in usage:
                units = worst
            else:
                units = usage['promptTokenCount'] + cfg['output_token_weight'] * (
                    usage.get('candidatesTokenCount', 0) + usage.get('thoughtsTokenCount', 0))
            charged += units
            record.update(usage=usage, charged_units=units,
                          model_version=body.get('modelVersion'))
            try:
                candidate = body['candidates'][0]
                record['finish_reason'] = candidate.get('finishReason')
                text_out = ''.join(p.get('text', '') for p in candidate['content']['parts'] if not p.get('thought'))
                (dest / 'raw_output.txt').write_text(text_out)
                value = strict_json(text_out)
                if stage == 'plan':
                    validate_plan(value)
                elif not isinstance(value, dict) or set(value) != {'java_source'} or not isinstance(value['java_source'], str):
                    raise ValueError('code_schema_error')
                if charged > remaining_units:
                    raise ValueError('provider_budget_violation')
                record['status'] = 'ok'
                write_json(dest / 'parsed.json', value)
            except (ValueError, TypeError, KeyError, IndexError) as error:
                value = None
                record.update(status='parse_or_structure_failure', error=str(error))
            write_json(path, record)
            return {'status': record['status'], 'parsed': value, 'charged_units': charged,
                    'usage': usage, 'model_version': record.get('model_version')}
        raise AssertionError('unreachable')


def create_schedule(manifest, repetitions):
    jobs = []
    for case in manifest['cases']:
        for repetition in range(repetitions):
            order = sorted(['B2', 'I'], key=lambda c: sha256(f'order/{case["case"]}/{repetition}/{c}'))
            for condition in order:
                jobs.append({'job_id': f'{case["case"]}-r{repetition}-{condition}',
                             'case': case['case'], 'repetition': repetition, 'condition': condition})
    return sorted(jobs, key=lambda j: sha256('schedule/' + j['case'] + '/' + str(j['repetition'])))


def run_phase(phase, repetitions, execute=False, evaluate=False):
    directory = RESULTS / phase
    manifest = json.loads((directory / 'manifest.json').read_text())
    schedule = create_schedule(manifest, repetitions)
    lock = {'created_utc': utc(), 'phase': phase, 'config': CONFIG,
            'manifest_sha256': sha256(directory / 'manifest.json'), 'jobs': schedule,
            'source_hashes': {n: sha256(ROOT / n) for n in ['run_experiment_v3.py', 'evaluate_v3.py', 'v3_junit_runner.java', 'v3_common.py']}}
    lock_path = directory / 'schedule_lock.json'
    if lock_path.exists():
        old = json.loads(lock_path.read_text())
        for field in ['config', 'manifest_sha256', 'jobs', 'source_hashes']:
            if old[field] != lock[field]:
                raise RuntimeError('Locked ' + field + ' differs; do not silently resume with new methods')
    elif execute:
        write_json(lock_path, lock)
    print(json.dumps({'phase': phase, 'jobs': len(schedule), 'nominal_generation_calls':
                      sum(1 if j['condition'] == 'B2' else 2 for j in schedule), 'execute': execute}), flush=True)
    if not execute:
        return
    client = Client(KEY_PATH.read_text().strip())
    cases = {c['case']: c for c in manifest['cases']}
    for job in schedule:
        dest = directory / 'jobs' / job['job_id']
        result_path = dest / 'result.json'
        if result_path.exists():
            previous = json.loads(result_path.read_text())
            if previous['status'] != 'started':
                continue
            raise RuntimeError('Uncertain interrupted job; inspect artifacts before resuming: ' + job['job_id'])
        record = dict(job, started_utc=utc(), status='started', charged_units=0)
        write_json(result_path, record)
        deadline = time.monotonic() + CONFIG['job_generation_timeout_seconds']
        plan = None
        if job['condition'] == 'I':
            r = client.call(prompt(cases[job['case']], 'plan'), PLAN_SCHEMA,
                            dest / 'plan', CONFIG['job_cost_units'], 'plan', deadline)
            record['charged_units'] += r['charged_units']
            if r['status'] != 'ok':
                record.update(status=r['status'], failed_stage='plan', finished_utc=utc())
                write_json(result_path, record)
                print(job['job_id'], record['status'], flush=True)
                continue
            plan = r['parsed']
        r = client.call(prompt(cases[job['case']], 'code', plan), CODE_SCHEMA, dest / 'code',
                        CONFIG['job_cost_units'] - record['charged_units'], 'code', deadline)
        record['charged_units'] += r['charged_units']
        record.update(status=r['status'], model_version=r.get('model_version'), finished_utc=utc())
        if r['status'] == 'ok':
            source = r['parsed']['java_source']
            (dest / 'GeneratedRegressionTest.java').write_text(source)
            record['source_sha256'] = sha256(source)
            if evaluate:
                from evaluate_v3 import evaluate as evaluate_suite
                ev = evaluate_suite(cases[job['case']], source, dest / 'evaluation', CONFIG['stability_repeats'])
                record['evaluation_classification'] = ev['classification']
        write_json(result_path, record)
        print(job['job_id'], record['status'], record.get('evaluation_classification', ''),
              'units=' + str(record['charged_units']), flush=True)
    records = [json.loads((directory / 'jobs' / j['job_id'] / 'result.json').read_text()) for j in schedule]
    write_json(directory / 'execution_summary.json', {'finished_utc': utc(), 'scheduled_jobs': len(schedule),
               'completed_records': len(records), 'generation_ok': sum(r['status'] == 'ok' for r in records),
               'charged_units': sum(r['charged_units'] for r in records)})


if __name__ == '__main__':
    p = argparse.ArgumentParser()
    p.add_argument('--phase', choices=['development', 'main'], default='development')
    p.add_argument('--repetitions', type=int, default=2)
    p.add_argument('--execute', action='store_true')
    p.add_argument('--evaluate', action='store_true')
    args = p.parse_args()
    run_phase(args.phase, args.repetitions, args.execute, args.evaluate)
