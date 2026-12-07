package com.electromove.charging.platform.u202211295.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202211295.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202211295.charging.application.commandservices.ChargingStationCommandService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ApplicationReadyEventHandler {
    private final ChargingStationCommandService chargingStationCommandService;

    public ApplicationReadyEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        log.info("Verifying if charging stations seeding is needed");
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
        log.info("Charging stations seeding verification finished");
    }
}
