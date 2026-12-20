package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void withoutTitle() {
        assertEquals("![cat](cat.png)", new Image("cat", "cat.png").serialize());
    }

    @Test
    void withTitle() {
        assertEquals("![cat](cat.png \"My cat\")",
                new Image("cat", "cat.png", "My cat").serialize());
    }

    @Test
    void nullTitleSameAsNoTitle() {
        assertEquals(new Image("a", "u"), new Image("a", "u", null));
    }

    @Test
    void equality() {
        assertNotEquals(new Image("a", "u"), new Image("a", "v"));
        assertNotEquals(new Image("a", "u"), new Image("b", "u"));
        assertNotEquals(new Image("a", "u", "t1"), new Image("a", "u", "t2"));
    }
}
