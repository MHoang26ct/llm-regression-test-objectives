# Cli-5-r0-I

## Failing behavior

```json
[
  {
    "test": "testStripLeadingHyphensNull(org.apache.commons.cli.GeneratedRegressionTest)",
    "exception": "java.lang.NullPointerException",
    "message": null,
    "trace": "java.lang.NullPointerException\n\tat org.apache.commons.cli.Util.stripLeadingHyphens(Util.java:36)\n\tat org.apache.commons.cli.GeneratedRegressionTest.testStripLeadingHyphensNull(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -33,6 +33,9 @@
      */
     static String stripLeadingHyphens(String str)
     {
+        if (str == null) {
+            return null;
+        }
         if (str.startsWith("--"))
         {
             return str.substring(2, str.length());

```

## Unchanged generated suite

```java
package org.apache.commons.cli; import org.junit.Test; import org.junit.Assert; public class GeneratedRegressionTest { @Test public void testStripLeadingHyphensNull() { Assert.assertNull(Util.stripLeadingHyphens(null)); } @Test public void testStripLeadingHyphensDouble() { Assert.assertEquals("test", Util.stripLeadingHyphens("--test")); } @Test public void testStripLeadingHyphensSingle() { Assert.assertEquals("test", Util.stripLeadingHyphens("-test")); } @Test public void testStripLeadingHyphensNone() { Assert.assertEquals("test", Util.stripLeadingHyphens("test")); } @Test public void testStripLeadingAndTrailingQuotesBoth() { Assert.assertEquals("test", Util.stripLeadingAndTrailingQuotes("\"test\"")); } @Test public void testStripLeadingAndTrailingQuotesLeading() { Assert.assertEquals("test", Util.stripLeadingAndTrailingQuotes("\"test")); } @Test public void testStripLeadingAndTrailingQuotesTrailing() { Assert.assertEquals("test", Util.stripLeadingAndTrailingQuotes("test\"")); } @Test public void testStripLeadingAndTrailingQuotesNone() { Assert.assertEquals("test", Util.stripLeadingAndTrailingQuotes("test")); } @Test public void testStripLeadingAndTrailingQuotesEmpty() { Assert.assertEquals("", Util.stripLeadingAndTrailingQuotes("")); } @Test public void testStripLeadingHyphensEmpty() { Assert.assertEquals("", Util.stripLeadingHyphens("")); } @Test public void testStripLeadingAndTrailingQuotesSingle() { Assert.assertEquals("", Util.stripLeadingAndTrailingQuotes("\"")); } @Test public void testStripLeadingHyphensTriple() { Assert.assertEquals("-test", Util.stripLeadingHyphens("---test")); } }
```
