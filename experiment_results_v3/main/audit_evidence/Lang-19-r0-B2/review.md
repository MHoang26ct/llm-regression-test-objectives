# Lang-19-r0-B2

## Failing behavior

```json
[
  {
    "test": "testNoSemicolon(org.apache.commons.lang3.text.translate.GeneratedRegressionTest)",
    "exception": "java.lang.StringIndexOutOfBoundsException",
    "message": "String index out of range: 4",
    "trace": "java.lang.StringIndexOutOfBoundsException: String index out of range: 4\n\tat java.base/java.lang.StringLatin1.charAt(StringLatin1.java:47)\n\tat java.base/java.lang.String.charAt(String.java:693)\n\tat org.apache.commons.lang3.text.translate.NumericEntityUnescaper.translate(NumericEntityUnescaper.java:54)\n\tat org.apache.commons.lang3.text.translate.GeneratedRegressionTest.testNoSemicolon(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  },
  {
    "test": "testShortInput(org.apache.commons.lang3.text.translate.GeneratedRegressionTest)",
    "exception": "java.lang.StringIndexOutOfBoundsException",
    "message": "String index out of range: 2",
    "trace": "java.lang.StringIndexOutOfBoundsException: String index out of range: 2\n\tat java.base/java.lang.StringLatin1.charAt(StringLatin1.java:47)\n\tat java.base/java.lang.String.charAt(String.java:693)\n\tat org.apache.commons.lang3.text.translate.NumericEntityUnescaper.translate(NumericEntityUnescaper.java:44)\n\tat org.apache.commons.lang3.text.translate.GeneratedRegressionTest.testShortInput(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  },
  {
    "test": "testEmptyHex(org.apache.commons.lang3.text.translate.GeneratedRegressionTest)",
    "exception": "java.lang.StringIndexOutOfBoundsException",
    "message": "String index out of range: 3",
    "trace": "java.lang.StringIndexOutOfBoundsException: String index out of range: 3\n\tat java.base/java.lang.StringLatin1.charAt(StringLatin1.java:47)\n\tat java.base/java.lang.String.charAt(String.java:693)\n\tat org.apache.commons.lang3.text.translate.NumericEntityUnescaper.translate(NumericEntityUnescaper.java:54)\n\tat org.apache.commons.lang3.text.translate.GeneratedRegressionTest.testEmptyHex(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -37,7 +37,7 @@
     public int translate(CharSequence input, int index, Writer out) throws IOException {
         int seqEnd = input.length();
         // Uses -2 to ensure there is something after the &#
-        if(input.charAt(index) == '&' && index < seqEnd - 1 && input.charAt(index + 1) == '#') {
+        if(input.charAt(index) == '&' && index < seqEnd - 2 && input.charAt(index + 1) == '#') {
             int start = index + 2;
             boolean isHex = false;
 
@@ -47,11 +47,16 @@
                 isHex = true;
 
                 // Check there's more than just an x after the &#
+                if(start == seqEnd) {
+                    return 0;
+                }
             }
 
             int end = start;
             // Note that this supports character codes without a ; on the end
-            while(input.charAt(end) != ';') 
+            while(end < seqEnd && ( (input.charAt(end) >= '0' && input.charAt(end) <= '9') ||
+                                    (input.charAt(end) >= 'a' && input.charAt(end) <= 'f') ||
+                                    (input.charAt(end) >= 'A' && input.charAt(end) <= 'F') ) )
             {
                 end++;
             }
@@ -76,8 +81,9 @@
                 out.write(entityValue);
             }
 
+            boolean semiNext = (end != seqEnd) && (input.charAt(end) == ';');
 
-            return 2 + (end - start) + (isHex ? 1 : 0) + 1;
+            return 2 + (end - start) + (isHex ? 1 : 0) + (semiNext ? 1 : 0);
         }
         return 0;
     }

```

## Unchanged generated suite

```java
package org.apache.commons.lang3.text.translate;import java.io.IOException;import java.io.StringWriter;import org.junit.Assert;import org.junit.Test;public class GeneratedRegressionTest {@Test public void testDecimalEntity() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#65;", 0, writer);Assert.assertEquals("A", writer.toString());Assert.assertEquals(5, consumed);}@Test public void testHexEntity() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#x41;", 0, writer);Assert.assertEquals("A", writer.toString());Assert.assertEquals(6, consumed);}@Test public void testLargeEntity() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#x1D11E;", 0, writer);Assert.assertEquals(new String(Character.toChars(0x1D11E)), writer.toString());Assert.assertEquals(9, consumed);}@Test public void testNoSemicolon() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#65", 0, writer);Assert.assertEquals("A", writer.toString());Assert.assertEquals(4, consumed);}@Test public void testInvalidHexFormat() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#xG;", 0, writer);Assert.assertEquals("", writer.toString());Assert.assertEquals(0, consumed);}@Test public void testNonEntity() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("abc", 0, writer);Assert.assertEquals(0, consumed);}@Test public void testShortInput() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#", 0, writer);Assert.assertEquals(0, consumed);}@Test public void testEmptyHex() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#x", 0, writer);Assert.assertEquals(0, consumed);}@Test public void testInvalidNumber() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#99999999999999;", 0, writer);Assert.assertEquals(0, consumed);}@Test public void testCapitalX() throws IOException {NumericEntityUnescaper unescaper = new NumericEntityUnescaper();StringWriter writer = new StringWriter();int consumed = unescaper.translate("&#X41;", 0, writer);Assert.assertEquals("A", writer.toString());Assert.assertEquals(6, consumed);}}
```
