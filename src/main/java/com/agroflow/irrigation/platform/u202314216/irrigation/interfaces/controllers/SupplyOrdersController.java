package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.controllers;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202314216.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.InvalidSupplyOrderException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.CreateSupplyOrderResource;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms.CreateSupplyOrderCommandFromResourceAssembler;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms.SupplyOrderResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing endpoints for registering water supply reservation orders.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@RestController
@RequestMapping(value = "/api/v1/supply-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Supply Orders", description = "Operations for managing agricultural water supply reservation orders")
@RequiredArgsConstructor
public class SupplyOrdersController {

    private final SupplyOrderCommandService supplyOrderCommandService;

    /**
     * Registers a new water supply order and reserves the requested volume on the target water station.
     *
     * @param resource the supply order request payload
     * @return HTTP 201 Created with the registered {@link SupplyOrderResource}
     */
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            summary = "Create a new supply order",
            description = "Validates station eligibility, volume compatibility, and temporal rules, then registers a PENDING supply order."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Supply order successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid input data or future request timestamp"),
            @ApiResponse(responseCode = "404", description = "Water station not found"),
            @ApiResponse(responseCode = "409", description = "Water station unavailable or concurrency conflict"),
            @ApiResponse(responseCode = "422", description = "Volume unit mismatch or insufficient available volume")
    })
    public ResponseEntity<SupplyOrderResource> createSupplyOrder(@Valid @RequestBody CreateSupplyOrderResource resource) {
        CreateSupplyOrderCommand command = CreateSupplyOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        SupplyOrder createdOrder = supplyOrderCommandService.handle(command)
                .orElseThrow(() -> new InvalidSupplyOrderException("error.supplyOrder.request.required"));
        SupplyOrderResource responseResource = SupplyOrderResourceFromEntityAssembler.toResourceFromEntity(createdOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseResource);
    }
}