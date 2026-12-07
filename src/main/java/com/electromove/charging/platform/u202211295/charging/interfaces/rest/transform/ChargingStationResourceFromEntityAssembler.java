package com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.EnergyResource;

public class ChargingStationResourceFromEntityAssembler {
    public static ChargingStationResource toResourceFromEntity(ChargingStation entity) {
        return new ChargingStationResource(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                new EnergyResource(entity.getAvailableEnergy().amount(), entity.getAvailableEnergy().unit().name()),
                entity.getActiveSessionId(),
                entity.getStationStatus().name());
    }
}
