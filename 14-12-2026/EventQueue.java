import java.util.Arrays;

public class EventQueue {
    public static final class Event {
        public final String name;

        public Event(String name) {
            this.name = name;
        }
    }

    public static Event[] growQueue(Event[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity cannot shrink the queue");
        }
        return Arrays.copyOf(current, newCapacity);
    }
}
