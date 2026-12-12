package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * REST response resource representing a registered water supply order without audit attributes.
 *
 * @param id              generated supply order identifier
 * @param stationId       associated water station identifier
 * @param farmCode        agricultural farm code
 * @param requestedVolume reserved water volume
 * @param orderStatus     current order lifecycle status
 * @param requestedAt     request timestamp formatted as {@code yyyy-MM-dd HH:mm:ss}
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Schema(description = "Registered water supply order response resource")
public record SupplyOrderResource(
        @Schema(description = "Generated supply order identifier", example = "1")
        Long id,

        @Schema(description = "Target water station identifier", example = "1")
        Long stationId,

        @Schema(description = "Agricultural farm code", example = "AGR456")
        String farmCode,

        @Schema(description = "Reserved water volume")
        WaterVolumeResource requestedVolume,

        @Schema(description = "Supply order status", example = "PENDING")
        OrderStatus orderStatus,

        @Schema(description = "Request timestamp", example = "2026-12-01 07:30:00", type = "string")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt
) {
}