package com.electromove.charging.platform.u202211295.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202211295.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202211295.charging.application.commandservices.ChargingStationCommandService;
import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ChargingStationCommandServiceImpl implements ChargingStationCommandService {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingStationCommandServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    @Override
    @Transactional
    public void handle(SeedChargingStationsCommand command) {
        if (chargingStationRepository.count() > 0) {
            return;
        }
        List.of(
                new ChargingStation("EM-200001", "LIM01", new Energy(new BigDecimal("80"), EnergyUnit.KWH)),
                new ChargingStation("EM-200002", "LIM02", new Energy(new BigDecimal("120000"), EnergyUnit.WH)),
                new ChargingStation("EM-200003", "LIM03", new Energy(new BigDecimal("0"), EnergyUnit.KWH)),
                new ChargingStation("EM-200004", "LIM04", new Energy(new BigDecimal("65.5"), EnergyUnit.KWH))
        ).forEach(chargingStationRepository::save);
    }
}
