package maksunova.md;

/**
 * хедер с размером от 1 до 6.
 */
public class Header extends Element {

    private final int lvl;
    private final String text;

    public Header(int lvl, String text) {
        if (lvl < 1 || lvl > 6) {
            throw new IllegalArgumentException("Уровень заголовка: 1..6");
        }
        this.lvl = lvl;
        this.text = text;
    }

    public Header(int lvl, Element element) {
        this(lvl, element.serialize());
    }

    /**
     * разложить в строку.
     * @return строку
     */
    @Override
    public String serialize() {
        return "#".repeat(lvl) + " " + text;
    }
}
