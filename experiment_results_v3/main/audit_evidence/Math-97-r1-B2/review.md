# Math-97-r1-B2

## Failing behavior

```json
[
  {
    "test": "testRootAtMax(org.apache.commons.math.analysis.GeneratedRegressionTest)",
    "exception": "java.lang.IllegalArgumentException",
    "message": "Function values at endpoints do not have different signs.  Endpoints: [0.0,5.0]  Values: [-5.0,0.0]",
    "trace": "java.lang.IllegalArgumentException: Function values at endpoints do not have different signs.  Endpoints: [0.0,5.0]  Values: [-5.0,0.0]\n\tat org.apache.commons.math.analysis.BrentSolver.solve(BrentSolver.java:141)\n\tat org.apache.commons.math.analysis.GeneratedRegressionTest.testRootAtMax(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  },
  {
    "test": "testRootAtMin(org.apache.commons.math.analysis.GeneratedRegressionTest)",
    "exception": "java.lang.IllegalArgumentException",
    "message": "Function values at endpoints do not have different signs.  Endpoints: [0.0,5.0]  Values: [0.0,5.0]",
    "trace": "java.lang.IllegalArgumentException: Function values at endpoints do not have different signs.  Endpoints: [0.0,5.0]  Values: [0.0,5.0]\n\tat org.apache.commons.math.analysis.BrentSolver.solve(BrentSolver.java:141)\n\tat org.apache.commons.math.analysis.GeneratedRegressionTest.testRootAtMin(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -135,17 +135,31 @@
         
         // Verify bracketing
         double sign = yMin * yMax;
-        if (sign >= 0) {
+        if (sign > 0) {
             // check if either value is close to a zero
+            if (Math.abs(yMin) <= functionValueAccuracy) {
+                setResult(min, 0);
+                ret = min;
+            } else if (Math.abs(yMax) <= functionValueAccuracy) {
+                setResult(max, 0);
+                ret = max;
+            } else {
                 // neither value is close to zero and min and max do not bracket root.
                 throw new IllegalArgumentException
                 ("Function values at endpoints do not have different signs." +
                         "  Endpoints: [" + min + "," + max + "]" + 
                         "  Values: [" + yMin + "," + yMax + "]");
-        } else {
+            }
+        } else if (sign < 0){
             // solve using only the first endpoint as initial guess
             ret = solve(min, yMin, max, yMax, min, yMin);
+        } else {
             // either min or max is a root
+            if (yMin == 0.0) {
+                ret = min;
+            } else {
+                ret = max;
+            }
         }
 
         return ret;

```

## Unchanged generated suite

```java
package org.apache.commons.math.analysis;import org.junit.Test;import org.junit.Assert;import org.apache.commons.math.FunctionEvaluationException;import org.apache.commons.math.MaxIterationsExceededException;public class GeneratedRegressionTest {private static class LinearFunction implements UnivariateRealFunction {private final double slope;private final double intercept;public LinearFunction(double slope, double intercept) {this.slope = slope;this.intercept = intercept;}public double value(double x) {return slope * x + intercept;}}@Test public void testSolveInterval() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));double result = solver.solve(0.0, 4.0);Assert.assertEquals(2.0, result, 1E-6);}@Test public void testSolveWithInitial() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));double result = solver.solve(0.0, 4.0, 3.0);Assert.assertEquals(2.0, result, 1E-6);}@Test(expected = IllegalArgumentException.class) public void testInvalidInterval() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));solver.solve(4.0, 0.0);}@Test(expected = IllegalArgumentException.class) public void testInitialOutsideInterval() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));solver.solve(0.0, 1.0, 5.0);}@Test public void testRootAtMin() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, 0.0));double result = solver.solve(0.0, 5.0);Assert.assertEquals(0.0, result, 1E-6);}@Test public void testRootAtMax() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -5.0));double result = solver.solve(0.0, 5.0);Assert.assertEquals(5.0, result, 1E-6);}@Test public void testInitialIsRoot() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));double result = solver.solve(0.0, 4.0, 2.0);Assert.assertEquals(2.0, result, 1E-6);}@Test public void testQuadraticFunction() throws Exception {UnivariateRealFunction func = new UnivariateRealFunction() {public double value(double x) {return x * x - 4.0;}};BrentSolver solver = new BrentSolver(func);double result = solver.solve(0.0, 5.0);Assert.assertEquals(2.0, result, 1E-6);}@Test public void testSignChangeAtEndpoints() throws Exception {BrentSolver solver = new BrentSolver(new LinearFunction(1.0, -2.0));double result = solver.solve(1.0, 3.0);Assert.assertEquals(2.0, result, 1E-6);}@Test public void testFunctionValueAccuracy() throws Exception {UnivariateRealFunction func = new UnivariateRealFunction() {public double value(double x) {return x - 2.0000000000001;}};BrentSolver solver = new BrentSolver(func);double result = solver.solve(0.0, 4.0);Assert.assertEquals(2.0, result, 1E-6);}}
```
