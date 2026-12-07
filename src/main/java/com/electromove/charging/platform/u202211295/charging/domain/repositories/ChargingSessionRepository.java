package com.electromove.charging.platform.u202211295.charging.domain.repositories;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;

public interface ChargingSessionRepository {
    ChargingSession save(ChargingSession chargingSession);
}
