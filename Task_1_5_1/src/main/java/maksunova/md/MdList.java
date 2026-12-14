package maksunova.md;

import java.util.ArrayList;
import java.util.List;

public class MdList extends Element {

    private final boolean ordered;
    private final List<Element> items;

    public MdList(Builder b) {
        this.ordered = b.ordered;
        this.items = List.copyOf(b.items);
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            String prefix = ordered ? (i + 1) + ". " : "- ";
            String indent = " ".repeat(prefix.length());

            String[] lines = items.get(i).serialize().split("\n", -1);
            if (i > 0) {
                sb.append('\n');
            }

            sb.append(prefix).append(lines[0]);
            for (int j = 1; j < lines.length; j++) {
                sb.append('\n').append(indent).append(lines[j]);
            }
        }
        return sb.toString();
    }

    public static class Builder {
        private boolean ordered = false;
        private final List<Element> items = new ArrayList<>();

        public Builder ordered() {
            this.ordered = true;
            return this;
        }

        public Builder unordered() {
            this.ordered = false;
            return this;
        }

        public Builder add(Element element) {
            items.add(element);
            return this;
        }

        public Builder add(Object value) {
            return add(value instanceof Element e ? e : new Text(String.valueOf(value)));
        }

        public MdList build() {
            return new MdList(this);
        }
    }

}
