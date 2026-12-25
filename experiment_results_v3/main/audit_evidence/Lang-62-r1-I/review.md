# Lang-62-r1-I

## Failing behavior

```json
[
  {
    "test": "testLargeNumericValueUnescape(org.apache.commons.lang.GeneratedRegressionTest)",
    "exception": "org.junit.ComparisonFailure",
    "message": "expected:<[&#65536;]> but was:<[\u0000]>",
    "trace": "org.junit.ComparisonFailure: expected:<[&#65536;]> but was:<[\u0000]>\n\tat org.junit.Assert.assertEquals(Assert.java:115)\n\tat org.junit.Assert.assertEquals(Assert.java:144)\n\tat org.apache.commons.lang.GeneratedRegressionTest.testLargeNumericValueUnescape(GeneratedRegressionTest.java:1)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)\n\tat java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62)\n\tat java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)\n\tat java.base/java.lang.reflect.Method.invoke(Method.java:566)\n\tat org.junit.runners.model.FrameworkMethod$1.runReflectiveCall(FrameworkMethod.java:50)\n\tat org.junit.internal.runners.model.ReflectiveCallable.run(ReflectiveCallable.java:12)\n\tat org.junit.runners.model.FrameworkMethod.invokeExplosively(FrameworkMethod.java:47)\n\tat org.junit.internal.runners.statements.InvokeMethod.evaluate(InvokeMethod.java:17)\n\tat org.junit.runners.ParentRunner.runLeaf(ParentRunner.java:325)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:78)\n\tat org.junit.runners.BlockJUnit4ClassRunner.runChild(BlockJUnit4ClassRunner.java:57)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runners.Suite.runChild(Suite.java:128)\n\tat org.junit.runners.Suite.runChild(Suite.java:27)\n\tat org.junit.runners.ParentRunner$3.run(ParentRunner.java:290)\n\tat org.junit.runners.ParentRunner$1.schedule(ParentRunner.java:71)\n\tat org.junit.runners.ParentRunner.runChildren(ParentRunner.java:288)\n\tat org.junit.runners.ParentRunner.access$000(ParentRunner.java:58)\n\tat org.junit.runners.ParentRunner$2.evaluate(ParentRunner.java:268)\n\tat org.junit.runners.ParentRunner.run(ParentRunner.java:363)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:137)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:115)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:105)\n\tat org.junit.runner.JUnitCore.run(JUnitCore.java:94)\n\tat V3JUnitRunner.main(v3_junit_runner.java:21)\n"
  }
]
```

## Repair

```diff
--- buggy.java
+++ fixed.java
@@ -847,6 +847,9 @@
                             } else {
                                 entityValue = Integer.parseInt(entityName.substring(1));
                             }
+                            if (entityValue > 0xFFFF) {
+                                entityValue = -1;
+                            }
                         } catch (NumberFormatException ex) {
                             entityValue = -1;
                         }
@@ -917,12 +920,17 @@
                                     case 'X' :
                                     case 'x' : {
                                         entityValue = Integer.parseInt(entityContent.substring(2), 16);
+                                        break;
                                     }
                                     default : {
                                         entityValue = Integer.parseInt(entityContent.substring(1), 10);
                                     }
                                 }
+                                if (entityValue > 0xFFFF) {
+                                    entityValue = -1;
+                                }
                             } catch (NumberFormatException e) {
+                                entityValue = -1;
                             }
                         }
                     } else { //escaped value content is an entity name

```

## Unchanged generated suite

```java
package org.apache.commons.lang; import org.junit.Test; import org.junit.Assert; public class GeneratedRegressionTest { @Test public void testBasicXmlEscape() { Assert.assertEquals("&amp;&lt;&quot;&apos;", Entities.XML.escape("&<\"'")); } @Test public void testBasicXmlUnescape() { Assert.assertEquals("&<\"'", Entities.XML.unescape("&amp;&lt;&quot;&apos;")); } @Test public void testNumericDecimalUnescape() { Assert.assertEquals("A", Entities.XML.unescape("&#65;")); } @Test public void testNumericHexUnescape() { Assert.assertEquals("A", Entities.XML.unescape("&#x41;")); } @Test public void testInvalidEntityUnescape() { Assert.assertEquals("&invalid;", Entities.XML.unescape("&invalid;")); } @Test public void testHtml40NonAsciiEscape() { Assert.assertEquals("&nbsp;", Entities.HTML40.escape("\u00A0")); } @Test public void testHighCharEscape() { Assert.assertEquals("&#256;", Entities.XML.escape("\u0100")); } @Test public void testMissingSemicolonUnescape() { Assert.assertEquals("&amp", Entities.XML.unescape("&amp")); } @Test public void testNestedAmpersandUnescape() { Assert.assertEquals("&&", Entities.XML.unescape("&amp;&")); } @Test public void testHtml40EntityNameLookup() { Assert.assertEquals("euro", Entities.HTML40.entityName(8364)); } @Test public void testEmptyNumericEntityUnescape() { Assert.assertEquals("&#;", Entities.XML.unescape("&#;")); } @Test public void testLargeNumericValueUnescape() { Assert.assertEquals("&#65536;", Entities.XML.unescape("&#65536;")); } }
```
