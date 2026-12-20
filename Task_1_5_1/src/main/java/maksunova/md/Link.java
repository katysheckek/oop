package maksunova.md;

/**
 * Ссылка с подписью.
 */
public class Link extends Element {
    private final String text;
    private final String url;

    /**
     * Создаёт ссылку.
     *
     * @param text текст элемента
     * @param url адрес ресурса
     */
    public Link(String text, String url) {
        this.text = text;
        this.url = url;
    }

    @Override
    public String serialize() {
        return "[" + text + "](" + url + ")";
    }
}
