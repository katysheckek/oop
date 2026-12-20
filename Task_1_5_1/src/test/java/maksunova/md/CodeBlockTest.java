package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void withLanguage() {
        CodeBlock block = new CodeBlock.Builder()
                .withLanguage("java")
                .addLine("int a = 1;")
                .addLine("int b = 2;")
                .build();
        assertEquals("```java\nint a = 1;\nint b = 2;\n```", block.serialize());
    }

    @Test
    void withoutLanguage() {
        CodeBlock block = new CodeBlock.Builder().addLine("x").build();
        assertEquals("```\nx\n```", block.serialize());
    }

    @Test
    void singleLine() {
        CodeBlock block = new CodeBlock.Builder().withLanguage("sh").addLine("ls").build();
        assertEquals("```sh\nls\n```", block.serialize());
    }

    @Test
    void equality() {
        CodeBlock a = new CodeBlock.Builder().withLanguage("c").addLine("x").build();
        CodeBlock b = new CodeBlock.Builder().withLanguage("c").addLine("x").build();
        CodeBlock c = new CodeBlock.Builder().withLanguage("java").addLine("x").build();
        assertEquals(a, b);
        assertNotEquals(a, c);
    }
}
