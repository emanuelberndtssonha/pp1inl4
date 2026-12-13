package ax.ha.pp1.smarthome.event;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Del B3. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Javadoc skriver du i del D.
public class EventLog<T extends Timestamped> {
    private final List<T> events = new ArrayList<>();

    public void add(T event) {
        if (event == null) {
            throw new IllegalArgumentException("Event is null");
        }
        int index = 0;
        while (index < events.size()&& !events.get(index).time().isAfter(event.time())) {
            index++;
        }
        events.add(index, event);
    }

    public int size() {
        return events.size();
    }

    public List<T> all() {
        return Collections.unmodifiableList(events);
    }

    public List<T> latest(int n) {
       if (n < 0){
           throw new IllegalArgumentException("n is negative");
       }
       int count = Math.min(n, events.size());
       List<T> result = new ArrayList<>(count);
       for (int i = events.size()-1; i >= events.size() - count; i--) {
           result.add(events.get(i));
       }
        return Collections.unmodifiableList(result);
    }
}
