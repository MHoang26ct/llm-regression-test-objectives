"""Shared, auditable utilities for the separate Defects4J V3 study."""
import hashlib
import json
import os
import re
import signal
import subprocess
import tempfile
import time
from datetime import datetime, timezone
from pathlib import Path

ROOT = Path(__file__).resolve().parent
RESULTS = ROOT / 'experiment_results_v3'
TOOLS = ROOT / '.tools'
WORK = ROOT / '.work_v3'
D4J_COMMIT = '8c16da8230843cdc918eaf4ddb449637f02b83c6'
JAVA_HOME = Path('/opt/homebrew/opt/openjdk@11/libexec/openjdk.jdk/Contents/Home')


def source_family(focal_class):
    """Keep renamed Lang/Math package versions in the same source-family cluster."""
    return re.sub(r'^org\.apache\.commons\.(lang|math)3\.', r'org.apache.commons.\1.', focal_class)


def utc():
    return datetime.now(timezone.utc).isoformat()


def sha256(value):
    if isinstance(value, Path):
        value = value.read_bytes()
    if isinstance(value, str):
        value = value.encode()
    return hashlib.sha256(value).hexdigest()


def write_json(path, data):
    path = Path(path)
    path.parent.mkdir(parents=True, exist_ok=True)
    fd, tmp = tempfile.mkstemp(prefix='.pending-', dir=path.parent)
    try:
        with os.fdopen(fd, 'w') as stream:
            json.dump(data, stream, ensure_ascii=False, indent=2, allow_nan=False)
            stream.write('\n')
            stream.flush()
            os.fsync(stream.fileno())
        os.replace(tmp, path)
    finally:
        if os.path.exists(tmp):
            os.unlink(tmp)


def environment():
    env = dict(os.environ)
    env.update(JAVA_HOME=str(JAVA_HOME), TZ='America/Los_Angeles',
               PERL5LIB=str((TOOLS / 'perl5/lib/perl5').resolve()),
               PATH=str(JAVA_HOME / 'bin') + ':/opt/homebrew/bin:/usr/bin:/bin:/usr/sbin:/sbin')
    return env


def command(args, cwd, log=None, timeout=300, env=None):
    """Kill the whole process group at timeout; retain both streams and metadata."""
    start = time.monotonic()
    proc = subprocess.Popen([str(x) for x in args], cwd=str(cwd), env=env or environment(),
                            stdout=subprocess.PIPE, stderr=subprocess.PIPE,
                            text=True, errors='replace', start_new_session=True)
    timed_out = False
    try:
        out, err = proc.communicate(timeout=timeout)
    except subprocess.TimeoutExpired:
        timed_out = True
        os.killpg(proc.pid, signal.SIGKILL)
        out, err = proc.communicate()
    record = {'command': [str(x) for x in args], 'cwd': str(cwd),
              'returncode': proc.returncode, 'timeout': timed_out,
              'duration_seconds': time.monotonic() - start,
              'stdout': out, 'stderr': err, 'finished_utc': utc()}
    if log:
        write_json(log, record)
    return record


def defects4j(args, cwd, log=None, timeout=600):
    return command([(TOOLS / 'defects4j/framework/bin/defects4j').resolve(), *args],
                   cwd=cwd, log=log, timeout=timeout)


def export_property(checkout, name, logdir):
    r = defects4j(['export', '-p', name, '-w', checkout], checkout,
                 logdir / ('export-' + name + '.json'))
    if r['returncode'] or r['timeout']:
        raise RuntimeError('Cannot export ' + name)
    return r['stdout'].strip()


def verify_framework():
    actual = command(['git', 'rev-parse', 'HEAD'], (TOOLS / 'defects4j').resolve())
    if actual['returncode'] or actual['stdout'].strip() != D4J_COMMIT:
        raise RuntimeError('Defects4J revision differs from the pinned revision')
    java = command([JAVA_HOME / 'bin/java', '-version'], ROOT)
    if java['returncode'] or 'version "11.' not in java['stderr']:
        raise RuntimeError('Pinned Java 11 unavailable')
    return {'defects4j_commit': D4J_COMMIT, 'java': java['stderr'].strip(),
            'timezone': environment()['TZ'], 'checked_utc': utc()}
