package maksunova.md;

/**
 * ilnk [name](url).
 */
public class Link extends Element {
    private final String text;
    private final String url;

    public Link(String text, String url) {
        this.text = text;
        this.url = url;
    }

    /**
     * понизить в строчку.
     *
     * @return форматированную строку
     */
    @Override
    public String serialize() {
        return "[" + text + "](" + url + ")";
    }
}
