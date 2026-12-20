package maksunova.md;

/**
 * Блок кода с указанием языка.
 */
public class CodeBlock extends Element {
    private final String language;
    private final String code;

    private CodeBlock(Builder b) {
        this.language = b.language;
        this.code = b.code.toString();
    }

    @Override
    public String serialize() {
        return "```" + language + "\n" + code + "\n```";
    }

    /**
     * Конструктор для сборки элемента CodeBlock.
     */
    public static class Builder {
        /**
         * Начинает сборку с настройками по умолчанию.
         */
        public Builder() {
        }

        private String language = "";
        private final StringBuilder code = new StringBuilder();

        /**
         * Задаёт язык блока кода.
         *
         * @param language язык для подсветки синтаксиса
         * @return этот же объект для дальнейшей настройки
         */
        public Builder withLanguage(String language) {
            this.language = language;
            return this;
        }

        /**
         * Добавляет строку кода.
         *
         * @param line строка кода
         * @return этот же объект для дальнейшей настройки
         */
        public Builder addLine(String line) {
            if (code.length() > 0) {
                code.append('\n');
            }
            code.append(line);
            return this;
        }

        /**
         * Собирает блок кода.
         *
         * @return готовый элемент Markdown
         */
        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }
}
