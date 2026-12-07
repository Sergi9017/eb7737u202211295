package com.electromove.charging.platform.u202211295.charging.interfaces.rest;

import com.electromove.charging.platform.u202211295.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202211295.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202211295.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = APPLICATION_JSON_VALUE)
public class ChargingStationsController {
    private final ChargingStationQueryService chargingStationQueryService;

    public ChargingStationsController(ChargingStationQueryService chargingStationQueryService) {
        this.chargingStationQueryService = chargingStationQueryService;
    }

    @GetMapping
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var chargingStations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var chargingStationResources = chargingStations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(chargingStationResources);
    }
}
