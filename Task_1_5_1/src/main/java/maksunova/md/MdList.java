package maksunova.md;

import java.util.ArrayList;
import java.util.List;

/**
 * Нумерованный или маркированный список.
 */
public class MdList extends Element {

    private final boolean ordered;
    private final List<Element> items;

    /**
     * Создаёт список.
     *
     * @param b настройки и пункты списка
     */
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

    /**
     * Конструктор для сборки элемента MdList.
     */
    public static class Builder {
        /**
         * Начинает сборку с настройками по умолчанию.
         */
        public Builder() {
        }

        private boolean ordered = false;
        private final List<Element> items = new ArrayList<>();

        /**
         * Включает нумерацию пунктов.
         *
         * @return этот же объект для дальнейшей настройки
         */
        public Builder ordered() {
            this.ordered = true;
            return this;
        }

        /**
         * Включает маркеры вместо номеров.
         *
         * @return этот же объект для дальнейшей настройки
         */
        public Builder unordered() {
            this.ordered = false;
            return this;
        }

        /**
         * Добавляет пункт в конец списка.
         *
         * @param element вложенный элемент
         * @return этот же объект для дальнейшей настройки
         */
        public Builder add(Element element) {
            items.add(element);
            return this;
        }

        /**
         * Добавляет пункт в конец списка.
         *
         * @param value содержимое элемента
         * @return этот же объект для дальнейшей настройки
         */
        public Builder add(Object value) {
            return add(value instanceof Element e ? e : new Text(String.valueOf(value)));
        }

        /**
         * Собирает список.
         *
         * @return готовый элемент Markdown
         */
        public MdList build() {
            return new MdList(this);
        }
    }

}
