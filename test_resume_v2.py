import tempfile
import unittest
from pathlib import Path
from resume_experiment_v2 import recover_runner
from run_experiment_v2 import Runner


class RecoveryTests(unittest.TestCase):
    def test_interrupted_call_not_reissued_and_counter_preserved(self):
        records=[dict(call=28,job_id='j',stage='tests',prompt='p',schema={},status='started')]
        with tempfile.TemporaryDirectory() as temp:
            def no_send(*args):
                self.fail('Interrupted request must not be reissued')
            runner=recover_runner(Runner,records)(temp,{'max_calls':28,'retries':1},'',send=no_send)
            self.assertEqual(runner.call('j','tests','p',{})['status'],'interrupted')
            self.assertEqual(runner.calls,28)
            self.assertEqual(runner.call('next','tests','p',{})['status'],'budget_exhausted')
            self.assertEqual(list(Path(temp).iterdir()),[])

    def test_completed_stage_reused_and_mismatch_rejected(self):
        records=[dict(call=3,job_id='j',stage='rules',prompt='p',schema={},status='ok',parsed={'rules':[]})]
        with tempfile.TemporaryDirectory() as temp:
            runner=recover_runner(Runner,records)(temp,{'max_calls':4,'retries':0},'')
            self.assertEqual(runner.call('j','rules','p',{})['parsed'],{'rules':[]})
            with self.assertRaises(ValueError):
                runner.call('j','rules','different',{})


if __name__=='__main__':
    unittest.main()
