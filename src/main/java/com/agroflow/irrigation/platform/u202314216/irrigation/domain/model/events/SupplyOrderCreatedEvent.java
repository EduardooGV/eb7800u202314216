package com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

/**
 * Domain event published after a valid {@code SupplyOrder} is persisted with its generated identifier
 * and before the enclosing transaction commits.
 *
 * @param stationId       identifier of the target water station
 * @param orderId         generated identifier of the persisted supply order
 * @param requestedVolume requested water volume to reserve
 * @param requestedAt     timestamp when the supply order was requested
 * @author Eduardo Alexander Gorbeña Vargas
 */
public record SupplyOrderCreatedEvent(
        Long stationId,
        Long orderId,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt
) {
}