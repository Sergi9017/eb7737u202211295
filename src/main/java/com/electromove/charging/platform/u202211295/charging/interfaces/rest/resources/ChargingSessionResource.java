package com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ChargingSessionResource(
        Long id,
        Long stationId,
        String vehiclePlate,
        EnergyResource requestedEnergy,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        String sessionStatus
) {
}
