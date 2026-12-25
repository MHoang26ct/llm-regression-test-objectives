# Cli-3-r0-B2

## Failing behavior

```json
[
  {
    "test": "testCreateValueNumber(org.apache.commons.cli.GeneratedRegressionTest)",
    "exception": "java.lang.AssertionError",
    "message": "expected: java.lang.Long<123> but was: java.lang.Integer<123>",
    "trace": "java.lang.AssertionError: expected: java.lang.Long<123> but was: java.lang.Integer<123>\n\tat org.junit.Assert.fail(Assert.java:88)\n\tat org.junit.Assert.failNotEquals(Assert.java:834)\n\tat org.junit.Assert.assertEquals(Assert.java:118)\n\tat org.junit.Assert.assertEquals(Assert.java:144)\n\tat org.apache.commons.cli.GeneratedRegressionTest.testCreateValueNumber(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -158,7 +158,17 @@
     {
         try
         {
-            return org.apache.commons.lang.math.NumberUtils.createNumber(str);
+            if( str != null )
+            {
+                if( str.indexOf('.') != -1 )
+                {
+                    return Double.valueOf(str);
+                }
+                else
+                {
+                    return Long.valueOf(str);
+                }
+            }
         }
         catch (NumberFormatException nfe)
         {

```

## Unchanged generated suite

```java
package org.apache.commons.cli; import org.junit.Assert; import org.junit.Test; import java.io.File; import java.net.URL; import java.util.Date; public class GeneratedRegressionTest { @Test public void testCreateValueString() { Assert.assertEquals("test", TypeHandler.createValue("test", PatternOptionBuilder.STRING_VALUE)); } @Test public void testCreateValueNumber() { Assert.assertEquals(Long.valueOf(123), TypeHandler.createValue("123", PatternOptionBuilder.NUMBER_VALUE)); Assert.assertEquals(Double.valueOf(1.23), TypeHandler.createValue("1.23", PatternOptionBuilder.NUMBER_VALUE)); } @Test public void testCreateValueClass() { Assert.assertEquals(String.class, TypeHandler.createValue("java.lang.String", PatternOptionBuilder.CLASS_VALUE)); } @Test public void testCreateValueFile() { File f = (File) TypeHandler.createValue("test.txt", PatternOptionBuilder.FILE_VALUE); Assert.assertEquals("test.txt", f.getName()); } @Test public void testCreateValueURL() throws Exception { URL u = (URL) TypeHandler.createValue("http://www.apache.org", PatternOptionBuilder.URL_VALUE); Assert.assertEquals("http", u.getProtocol()); } @Test public void testCreateNumberInvalid() { Assert.assertNull(TypeHandler.createNumber("abc")); Assert.assertNull(TypeHandler.createNumber(null)); } @Test public void testCreateClassInvalid() { Assert.assertNull(TypeHandler.createClass("non.existent.Class")); } @Test public void testCreateURLInvalid() { Assert.assertNull(TypeHandler.createURL("not-a-url")); } @Test public void testCreateDate() { Assert.assertNull(TypeHandler.createDate("2023-01-01")); } @Test public void testCreateFiles() { Assert.assertNull(TypeHandler.createFiles("file1,file2")); } @Test public void testCreateObjectInvalid() { Assert.assertNull(TypeHandler.createObject("non.existent.Class")); } @Test public void testCreateValueUnknown() { Assert.assertNull(TypeHandler.createValue("test", Object.class)); } }
```
