package maksunova.md;

import java.util.Objects;

/**
 * text.
 */
public class Text extends Element {

    protected final String value;

    public Text(String value) {
        this.value = Objects.requireNonNull(value);
    }

    public Text(Element element) {
        this(element.serialize());
    }

    /**
     * сериализация в строку.
     *
     * @return значение
     */
    @Override
    public String serialize() {
        return value;
    }


    /**
     * жирный текст.
     */
    public static class Bold extends Text {

        public Bold(String v) {
            super("**" + v + "**");
        }

        public Bold(Element e) {
            this(e.serialize());
        }
    }

    /**
     * италик.
     */
    public static class Italic extends Text {

        public Italic(String v)  {
            super("*" + v + "*");
        }

        public Italic(Element e) {
            this(e.serialize());
        }
    }

    /**
     * зачеркнутый.
     */
    public static class Strikethrough extends Text {

        public Strikethrough(String v)  {
            super("~~" + v + "~~");
        }

        public Strikethrough(Element e) {
            this(e.serialize());
        }
    }

    /**
     * код.
     */
    public static class Code extends Text {
        public Code(String v) {
            super("`" + v + "`");
        }
    }
}
