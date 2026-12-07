package com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record EnergyResource(
        @NotNull(message = "{validation.not-null}")
        BigDecimal amount,

        @NotBlank(message = "{validation.not-blank}")
        String unit
) {
}
