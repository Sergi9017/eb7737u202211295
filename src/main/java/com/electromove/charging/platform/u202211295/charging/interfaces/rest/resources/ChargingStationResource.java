package com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources;

public record ChargingStationResource(
        Long id,
        String stationCode,
        String locationCode,
        EnergyResource availableEnergy,
        Long activeSessionId,
        String stationStatus
) {
}
