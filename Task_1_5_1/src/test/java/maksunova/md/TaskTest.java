package maksunova.md;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void doneTask() {
        assertEquals("- [x] buy milk", new Task(true, "buy milk").serialize());
    }

    @Test
    void notDoneTask() {
        assertEquals("- [ ] buy milk", new Task(false, "buy milk").serialize());
    }

    @Test
    void taskFromElement() {
        assertEquals("- [x] **a**", new Task(true, new Text.Bold("a")).serialize());
    }

    @Test
    void equality() {
        assertEquals(new Task(true, "a"), new Task(true, "a"));
        assertNotEquals(new Task(true, "a"), new Task(false, "a"));
        assertNotEquals(new Task(true, "a"), new Task(true, "b"));
    }
}
