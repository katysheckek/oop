package maksunova;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MainTest {

    /** Random, который всегда возвращает одно и то же значение. */
    private static Random fixed(double value) {
        return new Random() {
            @Override
            public double nextDouble() {
                return value;
            }
        };
    }

    @Test
    void valuesAboveFiveAreBold() {
        String expected = String.join("\n",
                "| Index | Random | ",
                "| -----:| ------ | ",
                "| 1 | **9** | ",
                "| 2 | **9** | ",
                "| 3 | **9** | ",
                "| 4 | **9** | ",
                "| 5 | **9** | ");
        assertEquals(expected, Main.buildTable(fixed(0.95)).serialize());
    }

    @Test
    void valuesUpToFiveArePlain() {
        String expected = String.join("\n",
                "| Index | Random | ",
                "| -----:| ------ | ",
                "| 1 | 5 | ",
                "| 2 | 5 | ",
                "| 3 | 5 | ",
                "| 4 | 5 | ",
                "| 5 | 5 | ");
        assertEquals(expected, Main.buildTable(fixed(0.55)).serialize());
    }

    @Test
    void randomTableHasCorrectStructure() {
        String[] lines = Main.buildTable(new Random()).serialize().split("\n");
        assertEquals(7, lines.length); // заголовок + разделитель + 5 строк
        assertEquals("| Index | Random | ", lines[0]);
        assertEquals("| -----:| ------ | ", lines[1]);
        for (int i = 1; i <= 5; i++) {
            assertTrue(lines[i + 1].matches("\\| " + i + " \\| (\\*\\*[6-9]\\*\\*|[0-5]) \\| "),
                    "Неверная строка: " + lines[i + 1]);
        }
    }

    @Test
    void mainPrintsTable() {
        PrintStream original = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        try {
            Main.main(new String[0]);
        } finally {
            System.setOut(original);
        }
        String[] lines = out.toString().strip().split("\\R");
        assertEquals(7, lines.length);
        assertTrue(lines[0].startsWith("| Index | Random |"));
    }
}
