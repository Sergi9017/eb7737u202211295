package com.electromove.charging.platform.u202211295.charging.application.internal.queryservices;

import com.electromove.charging.platform.u202211295.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202211295.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingStationQueryServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
