package maksunova.md;

/**
 * цитаты великих обертка марка вниз.
 */
public class Quote extends Element {
    private String text;

    public Quote(String text) {
        this.text = text;
    }

    public Quote(Element element) {
        this(element.serialize());
    }

    /**
     * сбросить понизить до строеи фу.
     * @return отформатиорванную строку
     */
    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (String line : text.split("\n", -1)) {
            if (sb.length() > 0) sb.append('\n');
            sb.append("> ").append(line);
        }
        return sb.toString();
    }
}
