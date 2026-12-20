package maksunova.md;

import java.util.Objects;

/**
 * Базовый элемент Markdown.
 */
public abstract class Element {
    /**
     * Инициализирует базовую часть элемента.
     */
    public Element() {
    }

    /**
     * Преобразует элемент в строку Markdown.
     *
     * @return разметка элемента
     */
    public abstract String serialize();

    /**
     * оверрайд равенства элементов. использование serialize().
     *
     * @param o   the reference object with which to compare.
     * @return true/false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || o.getClass() != getClass()) {
            return false;
        }
        return serialize().equals(((Element) o).serialize());
    }

    /**
     * оверайд хешкода.
     *
     * @return хешкод объекта
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), serialize());
    }

    @Override
    public String toString() {
        return serialize();
    }
}
