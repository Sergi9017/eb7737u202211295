package com.electromove.charging.platform.u202211295.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202211295.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202211295.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.EnergyUnit;
import lombok.Getter;

@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {
    private static final String STATION_CODE_PATTERN = "^EM-\\d{6}$";

    private Long id;

    private String stationCode;

    private String locationCode;

    private Energy availableEnergy;

    private Long activeSessionId;

    private Long version;

    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        if (stationCode == null || !stationCode.matches(STATION_CODE_PATTERN)) {
            throw new IllegalArgumentException("Station code must follow the format EM-XXXXXX");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code is required");
        }
        if (availableEnergy == null) {
            throw new IllegalArgumentException("Available energy is required");
        }
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
    }

    public static ChargingStation reconstitute(
            Long id,
            String stationCode,
            String locationCode,
            Energy availableEnergy,
            Long activeSessionId,
            Long version) {
        var chargingStation = new ChargingStation(stationCode, locationCode, availableEnergy);
        chargingStation.id = id;
        chargingStation.activeSessionId = activeSessionId;
        chargingStation.version = version;
        return chargingStation;
    }

    public StationStatus getStationStatus() {
        return availableEnergy.isPositive() && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public boolean operatesIn(EnergyUnit unit) {
        return availableEnergy.unit() == unit;
    }

    public boolean hasEnoughEnergyFor(Energy requestedEnergy) {
        return !requestedEnergy.isGreaterThan(availableEnergy);
    }

    public boolean isAssignedTo(Long sessionId) {
        return sessionId != null && sessionId.equals(activeSessionId);
    }

    public void reserveEnergy(Long sessionId, Energy requestedEnergy) {
        if (sessionId == null || sessionId <= 0) {
            throw new IllegalArgumentException("Session id must be positive");
        }
        if (!isEligibleForCharging()) {
            throw new IllegalStateException("Charging station is unavailable");
        }
        this.availableEnergy = availableEnergy.subtract(requestedEnergy);
        this.activeSessionId = sessionId;
    }
}
