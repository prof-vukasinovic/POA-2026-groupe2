package ui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ColorationJavaTest {

    @Test
    void protegeLesCaracteresHtmlEtLIndentation() {
        String html = ColorationJava.html("  a<b");
        assertTrue(html.contains("&nbsp;&nbsp;a&lt;b"));
    }

    @Test
    void coloreLesMotsCles() {
        assertTrue(ColorationJava.html("int x;").contains("'>int</font>"));
    }

    @Test
    void unMorceauVideResteVide() {
        assertEquals("", ColorationJava.html("abc", 1, 1));
    }
}
