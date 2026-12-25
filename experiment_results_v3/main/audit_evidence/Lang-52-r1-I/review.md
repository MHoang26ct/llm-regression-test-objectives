# Lang-52-r1-I

## Failing behavior

```json
[
  {
    "test": "testEscapeJavaForwardSlash(org.apache.commons.lang.GeneratedRegressionTest)",
    "exception": "org.junit.ComparisonFailure",
    "message": "expected:<[\\]/> but was:<[]/>",
    "trace": "org.junit.ComparisonFailure: expected:<[\\]/> but was:<[]/>\n\tat org.junit.Assert.assertEquals(Assert.java:115)\n\tat org.junit.Assert.assertEquals(Assert.java:144)\n\tat org.apache.commons.lang.GeneratedRegressionTest.testEscapeJavaForwardSlash(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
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
package org.apache.commons.lang; import org.junit.Test; import org.junit.Assert; import org.apache.commons.lang.exception.NestableRuntimeException; public class GeneratedRegressionTest { @Test public void testEscapeJavaBasic() { String input = "a\"b'c\n"; Assert.assertEquals("a\\\"b'c\\n", StringEscapeUtils.escapeJava(input)); } @Test public void testEscapeJavaScriptQuotes() { String input = "'test'"; Assert.assertEquals("\\'test\\'", StringEscapeUtils.escapeJavaScript(input)); } @Test public void testUnescapeJavaUnicode() { String input = "\\u0041"; Assert.assertEquals("A", StringEscapeUtils.unescapeJava(input)); } @Test public void testUnescapeJavaSpecialChars() { String input = "\\n\\r\\t"; Assert.assertEquals("\n\r\t", StringEscapeUtils.unescapeJava(input)); } @Test public void testEscapeSqlSimple() { String input = "O'Reilly"; Assert.assertEquals("O''Reilly", StringEscapeUtils.escapeSql(input)); } @Test public void testEscapeJavaNull() { Assert.assertNull(StringEscapeUtils.escapeJava(null)); } @Test public void testEscapeJavaNonAscii() { String input = "\u0100"; Assert.assertEquals("\\u0100", StringEscapeUtils.escapeJava(input)); } @Test public void testUnescapeJavaTrailingBackslash() { String input = "abc\\"; Assert.assertEquals("abc\\", StringEscapeUtils.unescapeJava(input)); } @Test public void testEscapeJavaForwardSlash() { String input = "/"; Assert.assertEquals("\\/", StringEscapeUtils.escapeJava(input)); } @Test public void testUnescapeJavaInvalidUnicode() { try { StringEscapeUtils.unescapeJava("\\uZZZZ"); Assert.fail("Expected NestableRuntimeException"); } catch (NestableRuntimeException e) {} } @Test public void testEscapeSqlEmpty() { Assert.assertEquals("", StringEscapeUtils.escapeSql("")); } @Test public void testEscapeJavaControlChar() { String input = "\u0001"; Assert.assertEquals("\\u0001", StringEscapeUtils.escapeJava(input)); } }
```
