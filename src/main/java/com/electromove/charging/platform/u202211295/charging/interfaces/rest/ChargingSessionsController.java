package com.electromove.charging.platform.u202211295.charging.interfaces.rest;

import com.electromove.charging.platform.u202211295.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform.CreateChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202211295.shared.interfaces.rest.transform.ResponseEntityAssembler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = APPLICATION_JSON_VALUE)
public class ChargingSessionsController {
    private final ChargingSessionCommandService chargingSessionCommandService;

    public ChargingSessionsController(ChargingSessionCommandService chargingSessionCommandService) {
        this.chargingSessionCommandService = chargingSessionCommandService;
    }

    @PostMapping
    public ResponseEntity<?> createChargingSession(@Valid @RequestBody CreateChargingSessionResource resource) {
        var createChargingSessionCommand = CreateChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = chargingSessionCommandService.handle(createChargingSessionCommand);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ChargingSessionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
