package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class MdListTest {

    @Test
    void unorderedByDefault() {
        MdList list = new MdList.Builder().add("a").add("b").build();
        assertEquals("- a\n- b", list.serialize());
    }

    @Test
    void ordered() {
        MdList list = new MdList.Builder().ordered().add("a").add("b").add("c").build();
        assertEquals("1. a\n2. b\n3. c", list.serialize());
    }

    @Test
    void switchBackToUnordered() {
        MdList list = new MdList.Builder().ordered().unordered().add("a").build();
        assertEquals("- a", list.serialize());
    }

    @Test
    void elementsAndNonStringValues() {
        MdList list = new MdList.Builder()
                .add(new Text.Bold("a"))
                .add(5)
                .add(new Link("l", "u"))
                .build();
        assertEquals("- **a**\n- 5\n- [l](u)", list.serialize());
    }

    @Test
    void multiLineItemInOrderedListUsesWiderIndent() {
        MdList list = new MdList.Builder().ordered().add(new Text("a\nb")).build();
        assertEquals("1. a\n   b", list.serialize());
    }

    @Test
    void emptyList() {
        assertEquals("", new MdList.Builder().build().serialize());
    }

    @Test
    void builtListIsNotAffectedByLaterBuilderChanges() {
        MdList.Builder builder = new MdList.Builder().add("a");
        MdList list = builder.build();
        builder.add("b");
        assertEquals("- a", list.serialize());
    }

    @Test
    void equality() {
        MdList a = new MdList.Builder().add("x").build();
        MdList b = new MdList.Builder().add("x").build();
        MdList c = new MdList.Builder().ordered().add("x").build();
        assertEquals(a, b);
        assertNotEquals(a, c);
    }
}
