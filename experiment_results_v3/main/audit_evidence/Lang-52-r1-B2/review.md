# Lang-52-r1-B2

## Failing behavior

```json
[
  {
    "test": "testEscapeSlash(org.apache.commons.lang.GeneratedRegressionTest)",
    "exception": "org.junit.ComparisonFailure",
    "message": "expected:<[\\]/> but was:<[]/>",
    "trace": "org.junit.ComparisonFailure: expected:<[\\]/> but was:<[]/>\n\tat org.junit.Assert.assertEquals(Assert.java:115)\n\tat org.junit.Assert.assertEquals(Assert.java:144)\n\tat org.apache.commons.lang.GeneratedRegressionTest.testEscapeSlash(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -232,6 +232,10 @@
                     case '\\':
                         out.write('\\');
                         out.write('\\');
+                        break;
+                    case '/':
+                        out.write('\\');
+                        out.write('/');
                         break;
                     default :
                         out.write(ch);

```

## Unchanged generated suite

```java
package org.apache.commons.lang;import org.junit.Test;import org.junit.Assert;import java.io.StringWriter;import java.io.IOException;public class GeneratedRegressionTest {@Test public void testEscapeJava() {Assert.assertEquals("\\n", StringEscapeUtils.escapeJava("\n"));Assert.assertEquals("\\\"", StringEscapeUtils.escapeJava("\""));Assert.assertEquals("\\\\", StringEscapeUtils.escapeJava("\\"));}@Test public void testUnescapeJava() {Assert.assertEquals("\n", StringEscapeUtils.unescapeJava("\\n"));Assert.assertEquals("\"", StringEscapeUtils.unescapeJava("\\\""));Assert.assertEquals("\\", StringEscapeUtils.unescapeJava("\\\\"));Assert.assertEquals("A", StringEscapeUtils.unescapeJava("\\u0041"));}@Test public void testEscapeJavaScript() {Assert.assertEquals("\\'", StringEscapeUtils.escapeJavaScript("'"));Assert.assertEquals("\\\"", StringEscapeUtils.escapeJavaScript("\""));}@Test public void testUnescapeJavaScript() {Assert.assertEquals("'", StringEscapeUtils.unescapeJavaScript("\\'"));Assert.assertEquals("\"", StringEscapeUtils.unescapeJavaScript("\\\""));}@Test public void testEscapeSql() {Assert.assertEquals("It''s", StringEscapeUtils.escapeSql("It's"));Assert.assertEquals("''", StringEscapeUtils.escapeSql("'"));Assert.assertEquals("", StringEscapeUtils.escapeSql(""));}@Test public void testNullInputs() {Assert.assertNull(StringEscapeUtils.escapeJava(null));Assert.assertNull(StringEscapeUtils.unescapeJava(null));Assert.assertNull(StringEscapeUtils.escapeHtml(null));Assert.assertNull(StringEscapeUtils.unescapeHtml(null));Assert.assertNull(StringEscapeUtils.escapeXml(null));Assert.assertNull(StringEscapeUtils.unescapeXml(null));Assert.assertNull(StringEscapeUtils.escapeSql(null));}@Test public void testWriterMethods() throws IOException {StringWriter sw = new StringWriter();StringEscapeUtils.escapeJava(sw, "\"");Assert.assertEquals("\\\"", sw.toString());sw = new StringWriter();StringEscapeUtils.unescapeJava(sw, "\\\"");Assert.assertEquals("\"", sw.toString());}@Test public void testUnicodeEscaping() {Assert.assertEquals("\\u0100", StringEscapeUtils.escapeJava("Ā"));Assert.assertEquals("\\u0001", StringEscapeUtils.escapeJava(""));}@Test public void testUnescapeUnicode() {Assert.assertEquals("Ā", StringEscapeUtils.unescapeJava("\\u0100"));Assert.assertEquals("A", StringEscapeUtils.unescapeJava("\\u0041"));}@Test(expected = IllegalArgumentException.class) public void testNullWriter() throws IOException {StringEscapeUtils.escapeJava(null, "test");}@Test public void testComplexUnescape() {Assert.assertEquals("\r\n\t", StringEscapeUtils.unescapeJava("\\r\\n\\t"));Assert.assertEquals("\\u1234", StringEscapeUtils.unescapeJava("\\\\u1234"));}@Test public void testEscapeSlash() {Assert.assertEquals("\\/", StringEscapeUtils.escapeJava("/"));}}
```
