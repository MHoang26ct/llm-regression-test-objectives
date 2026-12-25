# Cli-20-r0-I

## Failing behavior

```json
[
  {
    "test": "testLongOptionNotFoundStopAtNonOption(org.apache.commons.cli.GeneratedRegressionTest)",
    "exception": "java.lang.AssertionError",
    "message": "array lengths differed, expected.length=2 actual.length=1",
    "trace": "java.lang.AssertionError: array lengths differed, expected.length=2 actual.length=1\n\tat org.junit.Assert.fail(Assert.java:88)\n\tat org.junit.internal.ComparisonCriteria.assertArraysAreSameLength(ComparisonCriteria.java:76)\n\tat org.junit.internal.ComparisonCriteria.arrayEquals(ComparisonCriteria.java:37)\n\tat org.junit.Assert.internalArrayEquals(Assert.java:532)\n\tat org.junit.Assert.assertArrayEquals(Assert.java:283)\n\tat org.junit.Assert.assertArrayEquals(Assert.java:298)\n\tat org.apache.commons.cli.GeneratedRegressionTest.testLongOptionNotFoundStopAtNonOption(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -111,14 +111,19 @@
             // handle long option --foo or --foo=bar
             if (token.startsWith("--"))
             {
-                if (token.indexOf('=') != -1)
-                {
-                    tokens.add(token.substring(0, token.indexOf('=')));
-                    tokens.add(token.substring(token.indexOf('=') + 1, token.length()));
+                int pos = token.indexOf('=');
+                String opt = pos == -1 ? token : token.substring(0, pos); // --foo
+
+                if (!options.hasOption(opt) && stopAtNonOption)
+                {
+                    process(token);
                 }
                 else
                 {
-                    tokens.add(token);
+                    tokens.add(opt);
+                    if (pos != -1) {
+                        tokens.add(token.substring(pos + 1));
+                    }
                 }
             }
 

```

## Unchanged generated suite

```java
package org.apache.commons.cli; import org.junit.Test; import org.junit.Assert; public class GeneratedRegressionTest { @Test public void testFlattenLongOptionWithEquals() { Options options = new Options(); options.addOption("f", "file", true, "file"); PosixParser parser = new PosixParser(); String[] args = {"--file=test.txt"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"--file", "test.txt"}, result); } @Test public void testStopAtNonOption() { Options options = new Options(); options.addOption("a", false, "a"); PosixParser parser = new PosixParser(); String[] args = {"-a", "non-option"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"-a", "--", "non-option"}, result); } @Test public void testBurstGroupedShortOptions() { Options options = new Options(); options.addOption("a", false, "a"); options.addOption("b", false, "b"); PosixParser parser = new PosixParser(); String[] args = {"-ab"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"-a", "-b"}, result); } @Test public void testBurstWithArgumentInMiddle() { Options options = new Options(); options.addOption("a", false, "a"); options.addOption("b", true, "b"); PosixParser parser = new PosixParser(); String[] args = {"-abvalue"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"-a", "-b", "value"}, result); } @Test public void testLoneDash() { Options options = new Options(); PosixParser parser = new PosixParser(); String[] args = {"-"}; String[] result = parser.flatten(options, args, false); Assert.assertArrayEquals(new String[] {"-"}, result); } @Test public void testLongOptionWithoutEquals() { Options options = new Options(); options.addOption(null, "long", false, "long"); PosixParser parser = new PosixParser(); String[] args = {"--long"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"--long"}, result); } @Test public void testStopAtNonOptionIgnoredForKnownOption() { Options options = new Options(); options.addOption("a", false, "a"); PosixParser parser = new PosixParser(); String[] args = {"-a"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"-a"}, result); } @Test public void testBurstOptionNotFound() { Options options = new Options(); PosixParser parser = new PosixParser(); String[] args = {"-abc"}; String[] result = parser.flatten(options, args, false); Assert.assertArrayEquals(new String[] {"-abc"}, result); } @Test public void testLongOptionNotFoundStopAtNonOption() { Options options = new Options(); PosixParser parser = new PosixParser(); String[] args = {"--unknown"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"--", "--unknown"}, result); } @Test public void testMultipleArgumentsEatTheRest() { Options options = new Options(); PosixParser parser = new PosixParser(); String[] args = {"arg1", "arg2"}; String[] result = parser.flatten(options, args, true); Assert.assertArrayEquals(new String[] {"--", "arg1", "arg2"}, result); } }
```
