package maksunova.md;

public class Task extends Element {
    private final boolean done;
    private final String text;

    public Task(boolean done, String text) {
        this.done = done;
        this.text = text;
    }

    public Task(boolean done, Element element) {
        this(done, element.serialize());
    }

    @Override
    public String serialize() {
        return "- [" + (done ? "x" : " ") + "] " + text;
    }
}
