package com.electromove.charging.platform.u202211295.charging.application.commandservices;

import com.electromove.charging.platform.u202211295.charging.application.commands.SeedChargingStationsCommand;

public interface ChargingStationCommandService {
    void handle(SeedChargingStationsCommand command);
}
