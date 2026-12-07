package com.electromove.charging.platform.u202211295.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202211295.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingStationRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingSessionCreatedEventHandler(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @EventListener(ChargingSessionCreatedEvent.class)
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(ChargingSessionCreatedEvent event) {
        var chargingStation = chargingStationRepository.findById(event.getStationId())
                .orElseThrow(() -> new IllegalStateException("Charging station not found"));
        if (chargingStation.isAssignedTo(event.getSessionId())) {
            return;
        }
        chargingStation.reserveEnergy(event.getSessionId(), event.getRequestedEnergy());
        chargingStationRepository.save(chargingStation);
    }
}
