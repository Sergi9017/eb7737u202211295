package com.electromove.charging.platform.u202211295.charging.application.queryservices;

import com.electromove.charging.platform.u202211295.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;

import java.util.List;

public interface ChargingStationQueryService {
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
