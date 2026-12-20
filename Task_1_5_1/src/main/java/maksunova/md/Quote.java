package maksunova.md;

/**
 * Цитата из одной или нескольких строк.
 */
public class Quote extends Element {
    private String text;

    /**
     * Создаёт цитату.
     *
     * @param text текст элемента
     */
    public Quote(String text) {
        this.text = text;
    }

    /**
     * Создаёт цитату.
     *
     * @param element вложенный элемент
     */
    public Quote(Element element) {
        this(element.serialize());
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (String line : text.split("\n", -1)) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append("> ").append(line);
        }
        return sb.toString();
    }
}
