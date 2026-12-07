package com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.EnergyResource;

public class ChargingSessionResourceFromEntityAssembler {
    public static ChargingSessionResource toResourceFromEntity(ChargingSession entity) {
        return new ChargingSessionResource(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                new EnergyResource(entity.getRequestedEnergy().amount(), entity.getRequestedEnergy().unit().name()),
                entity.getRequestedAt(),
                entity.getSessionStatus().name());
    }
}
