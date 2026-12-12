package com.agroflow.irrigation.platform.u202314216.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.VolumeUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Command representing a request to register a new water supply reservation order.
 *
 * @param stationId   identifier of the target water station
 * @param farmCode    agricultural farm code (3 uppercase letters and 3 digits)
 * @param amount      requested water volume amount
 * @param unit        requested water volume measurement unit ({@code M3} or {@code L})
 * @param requestedAt timestamp when the order was requested in {@code America/Lima}
 * @author Eduardo Alexander Gorbeña Vargas
 */
public record CreateSupplyOrderCommand(
        Long stationId,
        String farmCode,
        BigDecimal amount,
        VolumeUnit unit,
        LocalDateTime requestedAt
) {
}