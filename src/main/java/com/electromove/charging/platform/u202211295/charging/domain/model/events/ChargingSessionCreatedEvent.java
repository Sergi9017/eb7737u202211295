package com.electromove.charging.platform.u202211295.charging.domain.model.events;

import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.time.LocalDateTime;

@Getter
public class ChargingSessionCreatedEvent extends ApplicationEvent {
    private final Long stationId;

    private final Long sessionId;

    private final Energy requestedEnergy;

    private final LocalDateTime requestedAt;

    public ChargingSessionCreatedEvent(Object source, Long stationId, Long sessionId, Energy requestedEnergy, LocalDateTime requestedAt) {
        super(source);
        this.stationId = stationId;
        this.sessionId = sessionId;
        this.requestedEnergy = requestedEnergy;
        this.requestedAt = requestedAt;
    }
}
