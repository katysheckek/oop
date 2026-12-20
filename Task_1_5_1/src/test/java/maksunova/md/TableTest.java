package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TableTest {

    private static String lines(String... lines) {
        return String.join("\n", lines);
    }

    @Test
    void headerAndSeparatorWithCenterings() {
        Table table = new Table.Builder()
                .withCenterings(Table.Centering.RIGHT, Table.Centering.LEFT)
                .addRow("Index", "Random")
                .build();
        assertEquals(lines(
                "| Index | Random | ",
                "| -----:| ------ | "), table.serialize());
    }

    @Test
    void rowsWithNumbersAndElements() {
        Table table = new Table.Builder()
                .withCenterings(Table.Centering.RIGHT, Table.Centering.LEFT)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .build();
        assertEquals(lines(
                "| Index | Random | ",
                "| -----:| ------ | ",
                "| 1 | **8** | ",
                "| 2 | 2 | "), table.serialize());
    }

    @Test
    void centerCentering() {
        Table table = new Table.Builder()
                .withCenterings(Table.Centering.CENTER)
                .addRow("abc")
                .build();
        assertEquals(lines(
                "| abc | ",
                "|:---:| "), table.serialize());
    }

    @Test
    void missingCenteringDefaultsToLeft() {
        Table table = new Table.Builder().addRow("abcd").build();
        assertEquals(lines(
                "| abcd | ",
                "| ---- | "), table.serialize());
    }

    @Test
    void separatorIsAtLeastThreeDashes() {
        Table table = new Table.Builder().addRow("a").build();
        assertEquals(lines(
                "| a | ",
                "| --- | "), table.serialize());
    }

    @Test
    void shortRowIsPaddedWithEmptyCells() {
        Table table = new Table.Builder()
                .addRow("a", "b")
                .addRow(1)
                .build();
        assertTrue(table.serialize().endsWith("| 1 |  | "));
    }

    @Test
    void tooLongRowIsRejected() {
        Table.Builder builder = new Table.Builder().addRow("a", "b");
        assertThrows(IllegalArgumentException.class, () -> builder.addRow(1, 2, 3));
    }

    @Test
    void rowLimitIncludesHeader() {
        Table.Builder builder = new Table.Builder().withRowLimit(2).addRow("h");
        builder.addRow(1);
        assertThrows(IllegalStateException.class, () -> builder.addRow(2));
    }

    @Test
    void invalidRowLimit() {
        assertThrows(IllegalArgumentException.class, () -> new Table.Builder().withRowLimit(0));
    }

    @Test
    void buildWithoutRowsFails() {
        assertThrows(IllegalStateException.class, () -> new Table.Builder().build());
    }

    @Test
    void pipeInCellIsEscaped() {
        Table table = new Table.Builder().addRow("h").addRow("a|b").build();
        assertTrue(table.serialize().contains("| a\\|b | "));
    }

    @Test
    void equality() {
        Table a = new Table.Builder().addRow("h").addRow(1).build();
        Table b = new Table.Builder().addRow("h").addRow(1).build();
        Table c = new Table.Builder().addRow("h").addRow(2).build();
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c);
    }
}
