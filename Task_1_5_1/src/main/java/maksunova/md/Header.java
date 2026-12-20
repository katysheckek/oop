package maksunova.md;

/**
 * Заголовок Markdown.
 */
public class Header extends Element {

    private final int lvl;
    private final String text;

    /**
     * Создаёт заголовок.
     *
     * @param lvl уровень от 1 до 6
     * @param text текст элемента
     */
    public Header(int lvl, String text) {
        if (lvl < 1 || lvl > 6) {
            throw new IllegalArgumentException("Уровень заголовка: 1..6");
        }
        this.lvl = lvl;
        this.text = text;
    }

    /**
     * Создаёт заголовок.
     *
     * @param lvl уровень от 1 до 6
     * @param element вложенный элемент
     */
    public Header(int lvl, Element element) {
        this(lvl, element.serialize());
    }

    @Override
    public String serialize() {
        return "#".repeat(lvl) + " " + text;
    }
}
