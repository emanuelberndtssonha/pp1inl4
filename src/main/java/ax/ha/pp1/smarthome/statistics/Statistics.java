package ax.ha.pp1.smarthome.statistics;

import ax.ha.pp1.smarthome.event.DeviceEvent;

import java.util.*;

// Del B4. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Din Comparator för mostUsed lägger du i en egen klass i det här paketet.
// Javadoc skriver du i del D.
public class Statistics {
    private final Map<String, String> roomById;
    private final List<DeviceEvent> events;

    public Statistics(Map<String, String> roomById, List<DeviceEvent> events) {
        this.roomById = Map.copyOf(roomById);
        this.events = List.copyOf(events);
    }

    public Map<String, Double> energyPerRoom() {
        Map<String, Double> result = new TreeMap<>();

        for (String room : roomById.values()) {
            result.put(room, 0.0);
        }
        for (DeviceEvent event : events) {
            String room = roomById.get(event.deviceId());
            if (room != null) {
                result.put(room, result.get(room) + event.energyWh());
            }
        }
        return Collections.unmodifiableMap(result);
    }

    public List<String> mostUsed(int n) {
        if (n<0) {
            throw new IllegalArgumentException("n får inte vara negativ");
        }

        Map<String, Integer> counts = new HashMap<>();
        for (DeviceEvent event : events) {
            String id = event.deviceId();

            if (roomById.containsKey(id)){
                counts.put(id, counts.getOrDefault(id,0) + 1);
            }
        }
        List<String> sortedIds = new ArrayList<>(counts.keySet());
        sortedIds.sort(new UsageComparator(counts));

        int limit = Math.min(n, sortedIds.size());
        return Collections.unmodifiableList(sortedIds.subList(0, limit));
    }
}
