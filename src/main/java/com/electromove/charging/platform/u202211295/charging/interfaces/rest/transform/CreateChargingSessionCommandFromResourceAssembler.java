package com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202211295.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.EnergyUnit;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class CreateChargingSessionCommandFromResourceAssembler {
    private static final DateTimeFormatter REQUESTED_AT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static CreateChargingSessionCommand toCommandFromResource(CreateChargingSessionResource resource) {
        return new CreateChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                new Energy(resource.requestedEnergy().amount(), toEnergyUnit(resource.requestedEnergy().unit())),
                toRequestedAt(resource.requestedAt()));
    }

    private static EnergyUnit toEnergyUnit(String unit) {
        try {
            return EnergyUnit.valueOf(unit);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Energy unit must be KWH or WH");
        }
    }

    private static LocalDateTime toRequestedAt(String requestedAt) {
        try {
            return LocalDateTime.parse(requestedAt, REQUESTED_AT_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Requested at must follow the format yyyy-MM-dd HH:mm:ss");
        }
    }
}
