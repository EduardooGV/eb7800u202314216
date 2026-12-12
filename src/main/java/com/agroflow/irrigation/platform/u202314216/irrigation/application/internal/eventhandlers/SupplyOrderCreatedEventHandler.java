package com.agroflow.irrigation.platform.u202314216.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.WaterStationNotFoundException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.WaterStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * Synchronous domain event handler reacting to {@link SupplyOrderCreatedEvent}.
 * Ensures event idempotency, revalidates water station rules, deducts requested volume,
 * and assigns {@code activeOrderId} within the caller's active transaction.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
@RequiredArgsConstructor
public class SupplyOrderCreatedEventHandler {

    private final WaterStationRepository waterStationRepository;

    /**
     * Handles a newly created supply order event synchronously within the active transaction.
     *
     * @param event the {@link SupplyOrderCreatedEvent} containing order and station identifiers
     */
    @EventListener
    public void on(SupplyOrderCreatedEvent event) {
        WaterStation station = waterStationRepository.findById(event.stationId())
                .orElseThrow(() -> new WaterStationNotFoundException(event.stationId()));

        if (Objects.equals(station.getActiveOrderId(), event.orderId())) {
            return;
        }

        station.assignSupplyOrder(event.orderId(), event.requestedVolume());
        waterStationRepository.save(station);
    }
}