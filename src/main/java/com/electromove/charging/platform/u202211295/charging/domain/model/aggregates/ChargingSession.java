package com.electromove.charging.platform.u202211295.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202211295.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202211295.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202211295.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {
    private static final String VEHICLE_PLATE_PATTERN = "^[A-Z]{3}\\d{3}$";
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private Long id;

    private Long stationId;

    private String vehiclePlate;

    private Energy requestedEnergy;

    private SessionStatus sessionStatus;

    private LocalDateTime requestedAt;

    public ChargingSession(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station id must be positive");
        }
        if (vehiclePlate == null || !vehiclePlate.matches(VEHICLE_PLATE_PATTERN)) {
            throw new IllegalArgumentException("Vehicle plate must have 3 uppercase letters followed by 3 digits");
        }
        if (requestedEnergy == null || !requestedEnergy.isPositive()) {
            throw new IllegalArgumentException("Requested energy must be greater than zero");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested at is required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested at must not be in the future");
        }
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.requestedAt = requestedAt;
        this.sessionStatus = SessionStatus.PENDING;
    }

    public void markAsCreated(Long generatedId) {
        if (generatedId == null) {
            throw new IllegalArgumentException("Generated id is required");
        }
        this.id = generatedId;
        this.registerDomainEvent(new ChargingSessionCreatedEvent(this, stationId, id, requestedEnergy, requestedAt));
    }
}
