package maksunova.md;

/**
 * Изображение с альтернативным текстом.
 */
public class Image extends Element {
    private final String alt;
    private final String url;
    private final String title; // может быть null

    /**
     * Создаёт изображение.
     *
     * @param alt альтернативный текст
     * @param url адрес ресурса
     */
    public Image(String alt, String url) {
        this(alt, url, null);
    }

    /**
     * Создаёт изображение.
     *
     * @param alt альтернативный текст
     * @param url адрес ресурса
     * @param title всплывающая подсказка
     */
    public Image(String alt, String url, String title) {
        this.alt = alt;
        this.url = url;
        this.title = title;
    }

    @Override
    public String serialize() {
        String t = (title == null) ? "" : " \"" + title + "\"";
        return "![" + alt + "](" + url + t + ")";
    }
}
