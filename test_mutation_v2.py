"""Compile generated JUnit controls without invoking the model or PIT."""
from pathlib import Path
import shutil
import subprocess
import tempfile
import unittest
from mutation_v2 import ROOT, HEADER, junit_method, lit, clock_dependent
from test_evaluate_v2 import fixtures


class MutationHarnessTests(unittest.TestCase):
    def test_clock_filter_is_identity_based_not_outcome_based(self):
        row={'mutatedClass':'org.research.testdesign.epbva.PetAgeValidator',
             'mutatedMethod':'validateBirthDate','lineNumber':'13',
             'mutator':'org.pitest.mutationtest.engine.gregor.mutators.NegateConditionalsMutator'}
        for status in ('KILLED','SURVIVED','NO_COVERAGE'):
            self.assertTrue(clock_dependent(dict(row,status=status)))
        self.assertFalse(clock_dependent(dict(row,lineNumber='16')))

    def test_large_integer_literal_compiles_as_long(self):
        self.assertEqual(lit(10**12),'1000000000000L')

    def test_calibration_oracles_survive_junit_translation(self):
        with tempfile.TemporaryDirectory(prefix='junit-v2-') as temp:
            p=Path(temp)
            shutil.copy(ROOT/'benchmark/pom.xml',p/'pom.xml')
            shutil.copytree(ROOT/'benchmark/src/main',p/'src/main')
            dest=p/'src/test/java/org/research/testdesign/generated'
            dest.mkdir(parents=True)
            bridge=p/'src/test/java/org/research/testdesign/bridge'
            bridge.mkdir()
            shutil.copy(ROOT/'benchmark/src/test/java/org/research/testdesign/bridge/StructuredTestBridge.java',bridge)
            methods=[]
            for unit,tests in fixtures().items():
                methods.extend(junit_method(unit,test,unit+'_'+str(i)) for i,test in enumerate(tests))
            (dest/'GeneratedB0Test.java').write_text(HEADER % 'B0'+'\n'.join(methods)+'\n}\n')
            result=subprocess.run(['mvn','-q','test'],cwd=p,capture_output=True,text=True,timeout=120)
            self.assertEqual(result.returncode,0,result.stdout+result.stderr)


if __name__=='__main__':
    unittest.main()
