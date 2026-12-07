package com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202211295.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;

public final class ChargingStationPersistenceAssembler {

    private ChargingStationPersistenceAssembler() {
    }

    public static ChargingStation toDomainFromPersistence(ChargingStationPersistenceEntity entity) {
        if (entity == null) return null;
        return ChargingStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new Energy(entity.getAvailableEnergy().getAmount(), entity.getAvailableEnergy().getUnit()),
                entity.getActiveSessionId(),
                entity.getVersion());
    }

    public static ChargingStationPersistenceEntity toPersistenceFromDomain(ChargingStation chargingStation) {
        if (chargingStation == null) return null;
        var entity = new ChargingStationPersistenceEntity();
        if (chargingStation.getId() != null) {
            entity.setId(chargingStation.getId());
        }
        entity.setStationCode(chargingStation.getStationCode());
        entity.setLocationCode(chargingStation.getLocationCode());
        entity.setAvailableEnergy(new EnergyEmbeddable(
                chargingStation.getAvailableEnergy().amount(),
                chargingStation.getAvailableEnergy().unit()));
        entity.setActiveSessionId(chargingStation.getActiveSessionId());
        entity.setVersion(chargingStation.getVersion());
        return entity;
    }
}
