package maksunova.md;

import java.util.Objects;

/**
 * Текст с разметкой Markdown.
 */
public class Text extends Element {

    /**
     * Текст с применённым форматированием.
     */
    protected final String value;

    /**
     * Создаёт текстовый элемент.
     *
     * @param value содержимое элемента
     */
    public Text(String value) {
        this.value = Objects.requireNonNull(value);
    }

    /**
     * Создаёт текстовый элемент.
     *
     * @param element вложенный элемент
     */
    public Text(Element element) {
        this(element.serialize());
    }

    @Override
    public String serialize() {
        return value;
    }

    /**
     * Полужирный текст.
     */
    public static class Bold extends Text {

        /**
         * Создаёт полужирный текст.
         *
         * @param v текст для форматирования
         */
        public Bold(String v) {
            super("**" + v + "**");
        }

        /**
         * Создаёт полужирный текст.
         *
         * @param e элемент для форматирования
         */
        public Bold(Element e) {
            this(e.serialize());
        }
    }

    /**
     * Текст курсивом.
     */
    public static class Italic extends Text {

        /**
         * Создаёт курсивный текст.
         *
         * @param v текст для форматирования
         */
        public Italic(String v)  {
            super("*" + v + "*");
        }

        /**
         * Создаёт курсивный текст.
         *
         * @param e элемент для форматирования
         */
        public Italic(Element e) {
            this(e.serialize());
        }
    }

    /**
     * Зачёркнутый текст.
     */
    public static class Strikethrough extends Text {

        /**
         * Создаёт зачёркнутый текст.
         *
         * @param v текст для форматирования
         */
        public Strikethrough(String v)  {
            super("~~" + v + "~~");
        }

        /**
         * Создаёт зачёркнутый текст.
         *
         * @param e элемент для форматирования
         */
        public Strikethrough(Element e) {
            this(e.serialize());
        }
    }

    /**
     * Встроенный фрагмент кода.
     */
    public static class Code extends Text {
        /**
         * Создаёт встроенный код.
         *
         * @param v текст для форматирования
         */
        public Code(String v) {
            super("`" + v + "`");
        }
    }
}
