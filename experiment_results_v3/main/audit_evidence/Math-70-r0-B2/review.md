# Math-70-r0-B2

## Failing behavior

```json
[
  {
    "test": "testBisectionSolverSolveWithInitial(org.apache.commons.math.analysis.solvers.GeneratedRegressionTest)",
    "exception": "java.lang.NullPointerException",
    "message": null,
    "trace": "java.lang.NullPointerException\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:88)\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:66)\n\tat org.apache.commons.math.analysis.solvers.BisectionSolver.solve(BisectionSolver.java:72)\n\tat org.apache.commons.math.analysis.solvers.GeneratedRegressionTest.testBisectionSolverSolveWithInitial(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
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
package org.apache.commons.math.analysis.solvers; import org.apache.commons.math.analysis.UnivariateRealFunction; import org.junit.Assert; import org.junit.Test; public class GeneratedRegressionTest { @Test public void testBisectionSolverLinear() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x - 2.0; } }; double result = solver.solve(f, 0.0, 4.0); Assert.assertEquals(2.0, result, 1E-6); } @Test public void testBisectionSolverQuadratic() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x * x - 4.0; } }; double result = solver.solve(f, 0.0, 3.0); Assert.assertEquals(2.0, result, 1E-6); } @Test public void testBisectionSolverNegativeRoot() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x + 2.0; } }; double result = solver.solve(f, -4.0, 0.0); Assert.assertEquals(-2.0, result, 1E-6); } @Test public void testBisectionSolverSmallInterval() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x - 1.0; } }; double result = solver.solve(f, 0.999999, 1.000001); Assert.assertEquals(1.0, result, 1E-6); } @Test(expected = org.apache.commons.math.MaxIterationsExceededException.class) public void testBisectionSolverMaxIterations() throws Exception { BisectionSolver solver = new BisectionSolver(); solver.setMaximalIterationCount(1); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x - 2.0; } }; solver.solve(f, 0.0, 10.0); } @Test public void testBisectionSolverConstructor() { BisectionSolver solver = new BisectionSolver(); Assert.assertEquals(100, solver.getMaximalIterationCount()); Assert.assertEquals(1E-6, solver.getAbsoluteAccuracy(), 1E-15); } @Test public void testBisectionSolverSolveWithInitial() throws Exception { BisectionSolver solver = new BisectionSolver(); UnivariateRealFunction f = new UnivariateRealFunction() { public double value(double x) { return x - 5.0; } }; double result = solver.solve(f, 0.0, 10.0, 5.0); Assert.assertEquals(5.0, result, 1E-6); } }
```
