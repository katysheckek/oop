package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeaderTest {

    @Test
    void allLevels() {
        for (int level = 1; level <= 6; level++) {
            assertEquals("#".repeat(level) + " Title", new Header(level, "Title").serialize());
        }
    }

    @Test
    void invalidLevels() {
        assertThrows(IllegalArgumentException.class, () -> new Header(0, "a"));
        assertThrows(IllegalArgumentException.class, () -> new Header(7, "a"));
    }

    @Test
    void headingFromElement() {
        assertEquals("## **a**", new Header(2, new Text.Bold("a")).serialize());
    }

    @Test
    void equality() {
        assertEquals(new Header(3, "a"), new Header(3, "a"));
        assertNotEquals(new Header(3, "a"), new Header(3, "b"));
        assertNotEquals(new Header(3, "a"), new Header(4, "a"));
    }
}
