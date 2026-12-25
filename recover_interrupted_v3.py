"""Conservative journal recovery: never repeat a request with uncertain output."""
import argparse
import json
from v3_common import RESULTS, utc, write_json


def recover(phase):
    directory = RESULTS / phase
    lock = json.loads((directory / 'schedule_lock.json').read_text())
    recovered = []
    for job in lock['jobs']:
        path = directory / 'jobs' / job['job_id'] / 'result.json'
        if not path.exists():
            continue
        record = json.loads(path.read_text())
        if record['status'] != 'started':
            continue
        original = path.parent / 'interrupted-intent.json'
        if not original.exists():
            write_json(original, record)
        attempts = []
        charged = 0
        for p in sorted(path.parent.rglob('attempt-*.json')):
            attempt = json.loads(p.read_text())
            units = attempt.get('charged_units', attempt['reserved_cost_units'])
            charged += units
            attempts.append({'path': str(p.relative_to(directory)), 'status': attempt['status'],
                             'charged_or_conservatively_reserved_units': units})
        # Even a saved response would be evaluated as the same sample, not
        # regenerated. This initial recovery deliberately records interruption.
        record.update(status='harness_interrupted', finished_utc=utc(), charged_units=charged,
                      recovery={'policy': 'no regeneration; unknown requests consume their full reservation',
                                'cause': 'outer background process lifetime was 120 seconds',
                                'attempts': attempts})
        write_json(path, record)
        recovered.append(record['job_id'])
    write_json(directory / 'interruption_recovery.json', {'recovered_utc': utc(), 'jobs': recovered,
               'no_requests_reissued': True})
    print('RECOVERED_WITHOUT_REGENERATION', recovered)


if __name__ == '__main__':
    parser = argparse.ArgumentParser()
    parser.add_argument('--phase', choices=['development', 'main'], required=True)
    recover(parser.parse_args().phase)
