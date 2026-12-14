package maksunova.md;

public class Image extends Element {
    private final String alt;
    private final String url;
    private final String title; // может быть null

    public Image(String alt, String url) {
        this(alt, url, null);
    }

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
