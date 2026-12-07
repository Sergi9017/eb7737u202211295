package com.electromove.charging.platform.u202211295.charging.domain.repositories;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

public interface ChargingStationRepository {
    Optional<ChargingStation> findById(Long id);

    List<ChargingStation> findAll();

    long count();

    ChargingStation save(ChargingStation chargingStation);
}
