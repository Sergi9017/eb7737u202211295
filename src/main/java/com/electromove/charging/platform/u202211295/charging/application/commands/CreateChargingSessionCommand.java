package com.electromove.charging.platform.u202211295.charging.application.commands;

import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

public record CreateChargingSessionCommand(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
}
