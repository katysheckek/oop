package maksunova.md;

/**
 * Пункт списка задач с флажком.
 */
public class Task extends Element {
    private final boolean done;
    private final String text;

    /**
     * Создаёт пункт списка задач.
     *
     * @param done признак выполнения задачи
     * @param text текст элемента
     */
    public Task(boolean done, String text) {
        this.done = done;
        this.text = text;
    }

    /**
     * Создаёт пункт списка задач.
     *
     * @param done признак выполнения задачи
     * @param element вложенный элемент
     */
    public Task(boolean done, Element element) {
        this(done, element.serialize());
    }

    @Override
    public String serialize() {
        return "- [" + (done ? "x" : " ") + "] " + text;
    }
}
