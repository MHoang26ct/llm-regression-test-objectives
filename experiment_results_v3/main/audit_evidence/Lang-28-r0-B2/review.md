# Lang-28-r0-B2

## Failing behavior

```json
[
  {
    "test": "testLargeValueEscaping(org.apache.commons.lang3.text.translate.GeneratedRegressionTest)",
    "exception": "java.lang.AssertionError",
    "message": "expected:<2> but was:<1>",
    "trace": "java.lang.AssertionError: expected:<2> but was:<1>\n\tat org.junit.Assert.fail(Assert.java:88)\n\tat org.junit.Assert.failNotEquals(Assert.java:834)\n\tat org.junit.Assert.assertEquals(Assert.java:645)\n\tat org.junit.Assert.assertEquals(Assert.java:631)\n\tat org.apache.commons.lang3.text.translate.GeneratedRegressionTest.testLargeValueEscaping(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -60,7 +60,13 @@
                 return 0;
             }
 
+            if(entityValue > 0xFFFF) {
+                char[] chrs = Character.toChars(entityValue);
+                out.write(chrs[0]);
+                out.write(chrs[1]);
+            } else {
                 out.write(entityValue);
+            }
             return 2 + (end - start) + (isHex ? 1 : 0) + 1;
         }
         return 0;

```

## Unchanged generated suite

```java
package org.apache.commons.lang3.text.translate; import org.junit.Test; import org.junit.Assert; import java.io.StringWriter; import java.io.IOException; public class GeneratedRegressionTest { @Test public void testDecimalEscaping() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#65;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(5, consumed); Assert.assertEquals("A", writer.toString()); } @Test public void testHexEscaping() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#x41;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(6, consumed); Assert.assertEquals("A", writer.toString()); } @Test public void testLargeValueEscaping() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#x1D11E;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(9, consumed); Assert.assertEquals(Character.toChars(0x1D11E).length, writer.toString().length()); } @Test public void testInvalidNumberFormat() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#z123;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(0, consumed); } @Test public void testNoMatch() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "abc"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(0, consumed); } @Test public void testNotAnEntity() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&notanentity;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(0, consumed); } @Test public void testHexUppercase() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#X41;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(6, consumed); Assert.assertEquals("A", writer.toString()); } @Test public void testLongDecimal() throws IOException { NumericEntityUnescaper unescaper = new NumericEntityUnescaper(); StringWriter writer = new StringWriter(); String input = "&#12345;"; int consumed = unescaper.translate(input, 0, writer); Assert.assertEquals(8, consumed); Assert.assertEquals(String.valueOf((char)12345), writer.toString()); } }
```
