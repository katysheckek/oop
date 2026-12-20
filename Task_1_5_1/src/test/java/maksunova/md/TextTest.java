package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import maksunova.md.Text;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void plainText() {
        Assertions.assertEquals("hello", new Text("hello").serialize());
    }

    @Test
    void nullIsRejected() {
        assertThrows(NullPointerException.class, () -> new Text((String) null));
    }

    @Test
    void textFromElement() {
        assertEquals("**x**", new Text(new Text.Bold("x")).serialize());
    }

    @Test
    void bold() {
        assertEquals("**a**", new Text.Bold("a").serialize());
    }

    @Test
    void italic() {
        assertEquals("*a*", new Text.Italic("a").serialize());
    }

    @Test
    void strikethrough() {
        assertEquals("~~a~~", new Text.Strikethrough("a").serialize());
    }

    @Test
    void inlineCode() {
        assertEquals("`a`", new Text.Code("a").serialize());
    }

    @Test
    void nestedFormatting() {
        assertEquals("***a***", new Text.Bold(new Text.Italic("a")).serialize());
        assertEquals("~~**a**~~", new Text.Strikethrough(new Text.Bold("a")).serialize());
    }

    @Test
    void equality() {
        assertEquals(new Text.Italic("a"), new Text.Italic("a"));
        assertNotEquals(new Text.Italic("a"), new Text.Italic("b"));
        assertNotEquals(new Text.Italic("a"), new Text.Bold("a"));
    }
}
