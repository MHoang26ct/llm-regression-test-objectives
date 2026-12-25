# Math-104-r1-B2

## Failing behavior

```json
[
  {
    "test": "testRegularizedGammaPValues(org.apache.commons.math.special.GeneratedRegressionTest)",
    "exception": "java.lang.AssertionError",
    "message": "expected:<0.6321205588285577> but was:<0.6321205587649603>",
    "trace": "java.lang.AssertionError: expected:<0.6321205588285577> but was:<0.6321205587649603>\n\tat org.junit.Assert.fail(Assert.java:88)\n\tat org.junit.Assert.failNotEquals(Assert.java:834)\n\tat org.junit.Assert.assertEquals(Assert.java:553)\n\tat org.junit.Assert.assertEquals(Assert.java:683)\n\tat org.apache.commons.math.special.GeneratedRegressionTest.testRegularizedGammaPValues(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -34,7 +34,7 @@
     private static final long serialVersionUID = -6587513359895466954L;
 
     /** Maximum allowed numerical error. */
-    private static final double DEFAULT_EPSILON = 10e-9;
+    private static final double DEFAULT_EPSILON = 10e-15;
 
     /** Lanczos coefficients */
     private static double[] lanczos =

```

## Unchanged generated suite

```java
package org.apache.commons.math.special; import org.junit.Assert; import org.junit.Test; import org.apache.commons.math.MathException; public class GeneratedRegressionTest { @Test public void testLogGamma() { Assert.assertTrue(Double.isNaN(Gamma.logGamma(0.0))); Assert.assertTrue(Double.isNaN(Gamma.logGamma(-1.0))); Assert.assertEquals(0.0, Gamma.logGamma(1.0), 1e-15); Assert.assertEquals(0.0, Gamma.logGamma(2.0), 1e-15); } @Test public void testRegularizedGammaPInvalidInputs() throws MathException { Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaP(Double.NaN, 1.0))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaP(1.0, Double.NaN))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaP(-1.0, 1.0))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaP(1.0, -1.0))); } @Test public void testRegularizedGammaPZero() throws MathException { Assert.assertEquals(0.0, Gamma.regularizedGammaP(1.0, 0.0), 1e-15); } @Test public void testRegularizedGammaPValues() throws MathException { Assert.assertEquals(0.6321205588285577, Gamma.regularizedGammaP(1.0, 1.0), 1e-15); } @Test public void testRegularizedGammaQInvalidInputs() throws MathException { Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaQ(Double.NaN, 1.0))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaQ(1.0, Double.NaN))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaQ(-1.0, 1.0))); Assert.assertTrue(Double.isNaN(Gamma.regularizedGammaQ(1.0, -1.0))); } @Test public void testRegularizedGammaQZero() throws MathException { Assert.assertEquals(1.0, Gamma.regularizedGammaQ(1.0, 0.0), 1e-15); } @Test public void testRegularizedGammaQValues() throws MathException { Assert.assertEquals(0.36787944117144233, Gamma.regularizedGammaQ(1.0, 1.0), 1e-15); } @Test public void testRegularizedGammaRelationship() throws MathException { double a = 2.0; double x = 0.5; double p = Gamma.regularizedGammaP(a, x); double q = Gamma.regularizedGammaQ(a, x); Assert.assertEquals(1.0, p + q, 1e-15); } @Test(expected = org.apache.commons.math.MaxIterationsExceededException.class) public void testRegularizedGammaPMaxIterations() throws MathException { Gamma.regularizedGammaP(1.0, 10.0, 1e-20, 1); } }
```
