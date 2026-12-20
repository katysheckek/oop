package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void serialize() {
        assertEquals("[Google](https://google.com)",
                new Link("Google", "https://google.com").serialize());
    }

    @Test
    void equality() {
        assertEquals(new Link("a", "u"), new Link("a", "u"));
        assertNotEquals(new Link("a", "u"), new Link("b", "u"));
        assertNotEquals(new Link("a", "u"), new Link("a", "v"));
    }
}
