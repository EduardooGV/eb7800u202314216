package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * REST request payload for creating a new water supply order.
 *
 * @param stationId       target water station identifier
 * @param farmCode        agricultural farm code (3 uppercase letters and 3 digits)
 * @param requestedVolume requested water volume object
 * @param requestedAt     request timestamp formatted as {@code yyyy-MM-dd HH:mm:ss}
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Schema(description = "Request payload to register a new water supply order")
public record CreateSupplyOrderResource(
        @Schema(description = "Target water station identifier", example = "1")
        @NotNull
        Long stationId,

        @Schema(description = "Agricultural farm code (3 uppercase letters + 3 digits)", example = "AGR456")
        @NotBlank
        String farmCode,

        @Schema(description = "Requested water volume")
        @NotNull
        @Valid
        WaterVolumeResource requestedVolume,

        @Schema(description = "Request date and time in America/Lima", example = "2026-12-01 07:30:00", type = "string")
        @NotNull
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt
) {
}