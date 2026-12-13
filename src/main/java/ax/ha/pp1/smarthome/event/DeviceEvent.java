package ax.ha.pp1.smarthome.event;

import java.time.LocalDateTime;

// Del B2. Lägg till felkontrollen enligt instruktionen. 
public record DeviceEvent(String deviceId, LocalDateTime time, EventType type,
                          double energyWh)
        implements Timestamped {
    public DeviceEvent{
        if (deviceId == null||deviceId.isBlank()) {
            throw new IllegalArgumentException("deviceId får inte vara null eller tom");
        }
        if (time == null) {
            throw new IllegalArgumentException("time får inte vara null");
        }
        if (type == null) {
            throw new IllegalArgumentException("type får inte vara null");
        }
        if (energyWh < 0) {
            throw new IllegalArgumentException("energyWh får inte vara negativ");
        }
    }
}
