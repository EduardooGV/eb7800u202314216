package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.controllers;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202314216.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms.WaterStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller exposing endpoints for querying water supply stations.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@RestController
@RequestMapping(value = "/api/v1/water-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Water Stations", description = "Operations for querying irrigation water supply stations")
@RequiredArgsConstructor
public class WaterStationsController {

    private final WaterStationQueryService waterStationQueryService;

    /**
     * Retrieves all water supply stations with their current available volume, active order ID,
     * and computed availability status.
     *
     * @return HTTP 200 OK with the list of {@link WaterStationResource} items
     */
    @GetMapping
    @Operation(
            summary = "Get all water stations",
            description = "Returns all registered water stations including nullable activeOrderId and computed stationStatus."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Water stations retrieved successfully")
    })
    public ResponseEntity<List<WaterStationResource>> getAllWaterStations() {
        List<WaterStationResource> resources = waterStationQueryService.handle(new GetAllWaterStationsQuery())
                .stream()
                .map(WaterStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}