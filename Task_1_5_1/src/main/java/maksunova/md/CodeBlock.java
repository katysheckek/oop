package maksunova.md;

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

    public static class Builder {
        private String language = "";
        private final StringBuilder code = new StringBuilder();

        public Builder withLanguage(String language) {
            this.language = language;
            return this;
        }

        public Builder addLine(String line) {
            if (code.length() > 0) code.append('\n');
            code.append(line);
            return this;
        }

        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }
}