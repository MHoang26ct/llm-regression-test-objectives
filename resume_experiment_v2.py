"""Resume a frozen run without replaying completed calls or resetting budgets.

Interrupted/in-flight stages stay missing, not silently regenerated. Failed jobs
remain failed. Uses the original source snapshot, with only recovery/progress added.
"""
import argparse
import fcntl
import hashlib
import importlib.util
import json
import os
from pathlib import Path
import sys
import time
from datetime import datetime, timezone


def recover_runner(base, records):
    class ResumedRunner(base):
        def __init__(self, *args, **kwargs):
            super().__init__(*args, **kwargs)
            self.calls = max((r['call'] for r in records), default=0)
            self.cached = {}
            for r in sorted(records, key=lambda r:r['call']):
                self.cached[(r['job_id'], r['stage'])] = r

        def call(self, job_id, stage, prompt, schema, assess=None):
            prior = self.cached.get((job_id, stage))
            if prior is not None:
                if prior['prompt'] != prompt or prior['schema'] != schema:
                    raise ValueError('Frozen request mismatch; refusing recovery')
                status = prior['status']
                if status == 'started' or prior.get('will_retry'):
                    status = 'interrupted'
                print(f'[recovered] {job_id} {stage}: {status}', flush=True)
                return {'status':status, 'quality':prior.get('quality') if status=='ok' else None,
                        'parsed':prior.get('parsed') if status=='ok' else None,
                        'last_attempt':f"attempt-{prior['call']:06d}.json"}
            print(f'[{datetime.now(timezone.utc).isoformat()}] {job_id} {stage}: request; run used {self.calls}/{self.config["max_calls"]}', flush=True)
            result = super().call(job_id, stage, prompt, schema, assess)
            print(f'[{datetime.now(timezone.utc).isoformat()}] {job_id} {stage}: {result["status"]}; run used {self.calls}', flush=True)
            return result
    return ResumedRunner


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('run',type=Path)
    parser.add_argument('--execute',action='store_true')
    parser.add_argument('--continue-circuit',action='store_true',help='Continue only jobs never sent after the service circuit opened')
    args=parser.parse_args()
    root=Path(__file__).resolve().parent
    run=args.run.resolve()
    manifest=json.loads((run/'manifest.json').read_text())
    if (run/'execution_status.json').exists() and not args.continue_circuit:
        raise SystemExit('Run already ended; refusing selective reruns')
    snapshot=run/'source_snapshot'
    # All original snapshot bytes must still match the pre-run manifest.
    for name,digest in manifest['source_sha256'].items():
        source=Path(name)
        relative=source.relative_to(root) if source.is_absolute() else source
        path=snapshot/relative
        if not path.exists() or hashlib.sha256(path.read_bytes()).hexdigest()!=digest:
            raise ValueError(f'Corrupt/missing snapshot: {relative}')
    def pending(job):
        path=run/(job['job_id']+'.json')
        if not path.exists():
            return True
        return args.continue_circuit and json.loads(path.read_text())['status'] in (
            'service_circuit_open','stage1_service_circuit_open')
    jobs=[j for j in manifest['schedule'] if pending(j)]
    records=[json.loads(p.read_text()) for p in sorted(run.glob('attempt-*.json'))]
    config=dict(manifest['config'])
    ledger=Path(config['budget_ledger'])
    config['budget_ledger']=str(ledger if ledger.is_absolute() else root/ledger)
    used=json.loads(Path(config['budget_ledger']).read_text())['reserved']
    print(f'{len(jobs)} unfinished jobs; {len(records)} retained attempts; global budget {used}/400',flush=True)
    if not args.execute:
        print('Plan only. Add --execute to continue. Interrupted stages will remain missing.',flush=True)
        return
    with (run/'resume.lock').open('a+') as lock:
        fcntl.flock(lock.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB)
        sys.path.insert(0,str(snapshot))
        spec=importlib.util.spec_from_file_location('frozen_runner',snapshot/'run_experiment_v2.py')
        frozen=importlib.util.module_from_spec(spec)
        spec.loader.exec_module(frozen)
        import evaluate_v2
        if Path(evaluate_v2.__file__).resolve()!=snapshot/'evaluate_v2.py':
            raise ValueError('Wrong evaluator import')
        units=json.loads((snapshot/'benchmark/benchmark_specs.json').read_text())['units']
        key=frozen.KEY_PATH.read_text().strip()
        if not key: raise ValueError('Empty key')
        event=run/f'recovery-{datetime.now(timezone.utc).strftime("%Y%m%dT%H%M%S%fZ")}.json'
        frozen.atomic_json(event,{'reason':'server restart cancelled original shell',
            'policy':'completed attempts immutable; interrupted stages stay missing; circuit-blocked unsent jobs may continue',
            'transport_amendment':'minimum 5 seconds between requests, including retries; honor JSON RetryInfo on HTTP 429',
            'continue_circuit':args.continue_circuit,
            'retained_attempts':len(records),'remaining_jobs':len(jobs),'global_reserved_before':used,
            'recovery_code_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),
            'pid':os.getpid(),'started_utc':datetime.now(timezone.utc).isoformat()})
        if args.continue_circuit:
            archive=run/(event.stem+'-prior-status')
            archive.mkdir()
            for job in jobs:
                path=run/(job['job_id']+'.json')
                if path.exists():
                    path.rename(archive/path.name)
            status_path=run/'execution_status.json'
            if status_path.exists():
                status_path.rename(archive/status_path.name)
        frozen.Runner=recover_runner(frozen.Runner,records)
        last_start=[0.0]
        def paced_send(prompt,schema,cfg,api_key):
            # Stay below observed free-tier 15 RPM, including retries.
            delay=5.0-(time.monotonic()-last_start[0])
            if delay>0:
                time.sleep(delay)
            last_start[0]=time.monotonic()
            response=frozen.transport(prompt,schema,cfg,api_key)
            if response.get('http_status')==429 and not response.get('retry_after'):
                try:
                    details=json.loads(response['body'])['error'].get('details',[])
                    delays=[float(d['retryDelay'].removesuffix('s')) for d in details
                            if d.get('@type','').endswith('google.rpc.RetryInfo')]
                    if delays:
                        response['retry_after']=str(max(delays)+1)
                except (ValueError,KeyError,TypeError):
                    pass
            return response
        calls=frozen.run_jobs(run,config,units,jobs,evaluate_v2,manifest['schemas'],key,send=paced_send)
        statuses={}
        for job in manifest['schedule']:
            result=json.loads((run/(job['job_id']+'.json')).read_text())
            statuses[result['status']]=statuses.get(result['status'],0)+1
        frozen.atomic_json(run/'execution_status.json',{
            'finished_utc':datetime.now(timezone.utc).isoformat(),'request_reservations':calls,
            'planned_jobs':len(manifest['schedule']),'job_statuses':statuses,
            'all_jobs_successful':statuses.get('ok',0)==len(manifest['schedule']),
            'recovery_record':event.name})
        print(json.dumps(statuses,indent=2),flush=True)


if __name__=='__main__':
    main()
