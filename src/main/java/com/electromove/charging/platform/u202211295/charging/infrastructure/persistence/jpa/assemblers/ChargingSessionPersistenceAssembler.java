package com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import com.electromove.charging.platform.u202211295.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;

public final class ChargingSessionPersistenceAssembler {

    private ChargingSessionPersistenceAssembler() {
    }

    public static ChargingSessionPersistenceEntity toPersistenceFromDomain(ChargingSession chargingSession) {
        if (chargingSession == null) return null;
        var entity = new ChargingSessionPersistenceEntity();
        if (chargingSession.getId() != null) {
            entity.setId(chargingSession.getId());
        }
        entity.setStationId(chargingSession.getStationId());
        entity.setVehiclePlate(chargingSession.getVehiclePlate());
        entity.setRequestedEnergy(new EnergyEmbeddable(
                chargingSession.getRequestedEnergy().amount(),
                chargingSession.getRequestedEnergy().unit()));
        entity.setSessionStatus(chargingSession.getSessionStatus());
        entity.setRequestedAt(chargingSession.getRequestedAt());
        return entity;
    }
}
