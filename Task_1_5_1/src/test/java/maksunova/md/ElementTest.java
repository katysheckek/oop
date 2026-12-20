package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ElementTest {

    @Test
    void toStringEqualsSerialize() {
        Element e = new Text.Bold("a");
        assertEquals("**a**", e.toString());
        assertEquals(e.serialize(), e.toString());
    }

    @Test
    void equalElementsAreEqual() {
        assertEquals(new Header(1, "A"), new Header(1, "A"));
        assertEquals(new Header(1, "A").hashCode(), new Header(1, "A").hashCode());
    }

    @Test
    void differentContentIsNotEqual() {
        assertNotEquals(new Header(1, "A"), new Header(2, "A"));
    }

    @Test
    void sameMarkupDifferentClassIsNotEqual() {
        assertNotEquals(new Text.Bold("a"), new Text("**a**"));
    }

    @Test
    void notEqualToNullAndOtherTypes() {
        Element e = new Text("a");
        assertNotEquals(null, e);
        assertNotEquals("a", e);
        assertEquals(e, e);
    }
}
