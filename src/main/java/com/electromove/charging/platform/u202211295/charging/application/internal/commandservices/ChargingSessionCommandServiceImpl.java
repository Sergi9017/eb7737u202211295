package com.electromove.charging.platform.u202211295.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202211295.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202211295.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202211295.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202211295.shared.application.result.Result;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

@Service
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
    private static final String CHARGING_STATION = "charging_station";
    private static final String STATION_UNAVAILABLE = "Charging station is unavailable";

    private final ChargingSessionRepository chargingSessionRepository;
    private final ChargingStationRepository chargingStationRepository;
    private final MessageSource messageSource;

    public ChargingSessionCommandServiceImpl(
            ChargingSessionRepository chargingSessionRepository,
            ChargingStationRepository chargingStationRepository,
            MessageSource messageSource) {
        this.chargingSessionRepository = chargingSessionRepository;
        this.chargingStationRepository = chargingStationRepository;
        this.messageSource = messageSource;
    }

    @Override
    @Transactional
    public Result<ChargingSession, ApplicationError> handle(CreateChargingSessionCommand command) {
        var chargingSession = new ChargingSession(
                command.stationId(),
                command.vehiclePlate(),
                command.requestedEnergy(),
                command.requestedAt());

        var chargingStation = chargingStationRepository.findById(command.stationId());
        if (chargingStation.isEmpty()) {
            return Result.failure(ApplicationError.notFound(CHARGING_STATION, command.stationId().toString()));
        }
        var station = chargingStation.get();
        if (!station.isEligibleForCharging()) {
            return Result.failure(ApplicationError.conflict(CHARGING_STATION, STATION_UNAVAILABLE));
        }
        if (!station.operatesIn(command.requestedEnergy().unit())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "energy-unit", toLocalizedMessage("error.energy-unit-mismatch.message")));
        }
        if (!station.hasEnoughEnergyFor(command.requestedEnergy())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "available-energy", toLocalizedMessage("error.insufficient-energy.message")));
        }

        try {
            return Result.success(chargingSessionRepository.save(chargingSession));
        } catch (RuntimeException e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ApplicationError.conflict(CHARGING_STATION, STATION_UNAVAILABLE));
        }
    }

    private String toLocalizedMessage(String key) {
        return messageSource.getMessage(key, null, LocaleContextHolder.getLocale());
    }
}
