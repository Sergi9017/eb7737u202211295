package com.electromove.charging.platform.u202211295.charging.application.commandservices;

import com.electromove.charging.platform.u202211295.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202211295.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202211295.shared.application.result.Result;

public interface ChargingSessionCommandService {
    Result<ChargingSession, ApplicationError> handle(CreateChargingSessionCommand command);
}
