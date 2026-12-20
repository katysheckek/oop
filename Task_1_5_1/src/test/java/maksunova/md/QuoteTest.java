package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void singleLine() {
        assertEquals("> hello", new Quote("hello").serialize());
    }

    @Test
    void multiLine() {
        assertEquals("> a\n> b\n> c", new Quote("a\nb\nc").serialize());
    }

    @Test
    void quoteFromElement() {
        assertEquals("> **a**", new Quote(new Text.Bold("a")).serialize());
    }

    @Test
    void emptyLineInsideQuote() {
        assertEquals("> a\n> \n> b", new Quote("a\n\nb").serialize());
    }

    @Test
    void equality() {
        assertEquals(new Quote("a"), new Quote("a"));
        assertNotEquals(new Quote("a"), new Quote("b"));
    }
}
