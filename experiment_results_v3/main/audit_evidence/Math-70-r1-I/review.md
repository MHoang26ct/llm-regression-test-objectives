# Math-70-r1-I

## Failing behavior

```json
[
  {
    "test": "testInitialGuess(org.apache.commons.math.analysis.solvers.GeneratedRegressionTest)",
    "exception": "java.lang.NullPointerException",
    "message": null,
    "trace": "java.lang.NullPointerException\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:88)\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:66)\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:72)\n\tat org.apache.commons.math.analysis.solvers.GeneratedRegressionTest.testInitialGuess(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -69,7 +69,7 @@
     /** {@inheritDoc} */
     public double solve(final UnivariateRealFunction f, double min, double max, double initial)
         throws MaxIterationsExceededException, FunctionEvaluationException {
-        return solve(min, max);
+        return solve(f, min, max);
     }
 
     /** {@inheritDoc} */

```

## Unchanged generated suite

```java
package org.apache.commons.math.analysis.solvers; import org.apache.commons.math.FunctionEvaluationException; import org.apache.commons.math.MaxIterationsExceededException; import org.apache.commons.math.analysis.UnivariateRealFunction; import org.junit.Assert; import org.junit.Test; public class GeneratedRegressionTest { @Test public void testLinearFunctionRoot() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x - 2.0; double root = solver.solve(f, 0.0, 5.0); Assert.assertEquals(2.0, root, 1e-6); } @Test(expected = Exception.class) public void testInvalidInterval() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x - 2.0; solver.solve(f, 5.0, 0.0); } @Test public void testNegativeRoot() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x + 3.0; double root = solver.solve(f, -5.0, 0.0); Assert.assertEquals(-3.0, root, 1e-6); } @Test(expected = MaxIterationsExceededException.class) public void testMaxIterationsExceeded() throws Exception { BisectionSolver solver = new BisectionSolver(); solver.setMaximalIterationCount(1); UnivariateRealFunction f = x -> x - 2.0; solver.solve(f, 0.0, 1.0); } @Test public void testNonLinearFunction() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x * x - 4.0; double root = solver.solve(f, 0.0, 3.0); Assert.assertEquals(2.0, root, 1e-6); } @Test(expected = Exception.class) public void testZeroInterval() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x; solver.solve(f, 2.0, 2.0); } @Test public void testSmallInterval() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x - 1.000000000001; double root = solver.solve(f, 1.0, 1.000000000002); Assert.assertEquals(1.000000000001, root, 1e-12); } @Test public void testInitialGuess() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = x -> x - 2.0; double root = solver.solve(f, 0.0, 4.0, 1.0); Assert.assertEquals(2.0, root, 1e-6); } }
```
