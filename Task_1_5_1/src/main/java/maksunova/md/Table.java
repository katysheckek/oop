package maksunova.md;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Таблица Markdown с заголовком.
 */
public class Table extends Element {

    /**
     * Выравнивание содержимого столбца.
     */
    public enum Centering {
        /** Выравнивание по левому краю. */
        LEFT,
        /** Выравнивание по центру. */
        CENTER,
        /** Выравнивание по правому краю. */
        RIGHT
    }

    /**
     * Выравнивание по левому краю.
     */
    public static final Centering CENT_LEFT = Centering.LEFT;
    /**
     * Выравнивание по центру.
     */
    public static final Centering CENT_CENTER = Centering.CENTER;
    /**
     * Выравнивание по правому краю.
     */
    public static final Centering CENT_RIGHT = Centering.RIGHT;

    private final List<Centering> centerings;
    private final List<List<String>> rows; // rows.get(0) - заголовок

    private Table(Builder b) {
        this.centerings = List.copyOf(b.centerings);
        this.rows = b.rows;
    }

    @Override
    public String serialize() {
        List<String> header = rows.get(0);
        StringBuilder sb = new StringBuilder();
        sb.append(formatRow(header)).append('\n');
        sb.append(formatSeparator(header));
        for (int i = 1; i < rows.size(); i++) {
            sb.append('\n').append(formatRow(rows.get(i)));
        }
        return sb.toString();
    }

    private String formatRow(List<String> row) {
        return "| " + String.join(" | ", row) + " | ";
    }

    private String formatSeparator(List<String> header) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < header.size(); i++) {
            String dashes = "-".repeat(Math.max(3, header.get(i).length()));
            Centering a = i < centerings.size() ? centerings.get(i) : Centering.LEFT;
            sb.append(switch (a) {
                case LEFT   -> " " + dashes + " ";
                case RIGHT  -> " " + dashes + ":";
                case CENTER -> ":" + dashes + ":";
            });
            sb.append('|');
        }
        return sb.append(' ').toString();
    }

    /**
     * Конструктор для сборки элемента Table.
     */
    public static class Builder {
        /**
         * Начинает сборку с настройками по умолчанию.
         */
        public Builder() {
        }

        private final List<Centering> centerings = new ArrayList<>();
        private final List<List<String>> rows = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Задаёт выравнивание столбцов.
         *
         * @param centerings выравнивание столбцов по порядку
         * @return этот же объект для дальнейшей настройки
         */
        public Builder withCenterings(Centering... centerings) {
            this.centerings.clear();
            this.centerings.addAll(Arrays.asList(centerings));
            return this;
        }

        /**
         * Ограничивает число строк таблицы.
         *
         * @param limit максимальное число строк вместе с заголовком
         * @return этот же объект для дальнейшей настройки
         */
        public Builder withRowLimit(int limit) {
            if (limit < 1) {
                throw new IllegalArgumentException("Лимит должен быть >= 1");
            }
            this.rowLimit = limit;
            return this;
        }

        /**
         * Добавляет строку, используя первую строку как заголовок.
         *
         * @param cells ячейки строки
         * @return этот же объект для дальнейшей настройки
         */
        public Builder addRow(Object... cells) {
            if (rows.size() >= rowLimit) {
                throw new IllegalStateException("Превышен лимит строк: " + rowLimit);
            }
            if (!rows.isEmpty() && cells.length > rows.get(0).size()) {
                throw new IllegalArgumentException("В строке больше ячеек, чем в заголовке");
            }
            List<String> row = new ArrayList<>();
            for (Object cell : cells) {
                String s = (cell instanceof Element e) ? e.serialize() : String.valueOf(cell);
                row.add(s.replace("|", "\\|"));
            }
            if (!rows.isEmpty()) {
                while (row.size() < rows.get(0).size()) {
                    row.add("");
                }
            }
            rows.add(row);
            return this;
        }

        /**
         * Собирает таблицу.
         *
         * @return готовый элемент Markdown
         */
        public Table build() {
            if (rows.isEmpty()) {
                throw new IllegalStateException("В таблице нет заголовка");
            }
            return new Table(this);
        }
    }
}
