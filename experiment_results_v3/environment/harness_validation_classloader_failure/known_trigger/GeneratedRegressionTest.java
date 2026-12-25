package org.apache.commons.lang3.text.translate;
import org.junit.Test;
import static org.junit.Assert.*;
public class GeneratedRegressionTest {
@Test public void checkSupplementaryCharacter() {
String input = new StringBuilder("\ud842\udfb7").append("A").toString();
assertEquals(input, org.apache.commons.lang3.StringEscapeUtils.escapeXml(input));
}}
