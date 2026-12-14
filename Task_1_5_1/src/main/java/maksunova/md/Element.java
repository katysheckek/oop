package maksunova.md;

import java.util.Objects;

/**
 *  обобщенный элемент из синтаксиса маркдаун.
 */
public abstract class Element {

    /**
     * метод перевода (serialization) элемента в String.
     *
     * @return возвращает итоговую строку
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
        if (this == o) return true;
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
