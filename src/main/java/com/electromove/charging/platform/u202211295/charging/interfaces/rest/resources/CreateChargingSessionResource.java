package com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateChargingSessionResource(
        @NotNull(message = "{validation.not-null}")
        Long stationId,

        @NotBlank(message = "{validation.not-blank}")
        String vehiclePlate,

        @NotNull(message = "{validation.not-null}")
        @Valid
        EnergyResource requestedEnergy,

        @NotBlank(message = "{validation.not-blank}")
        String requestedAt
) {
}
