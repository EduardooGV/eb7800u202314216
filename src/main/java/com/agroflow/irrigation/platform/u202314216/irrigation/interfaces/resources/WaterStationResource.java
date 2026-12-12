package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations.StationStatus;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * REST response resource representing a water supply station without persistence version or audit attributes.
 *
 * @param id              water station identifier
 * @param stationCode     unique business code ({@code AF-XXXXXX})
 * @param locationCode    geographical location code
 * @param availableVolume available water volume for new reservations
 * @param activeOrderId   currently assigned supply order identifier (included even if null)
 * @param stationStatus   computed operational availability status
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Schema(description = "Water supply station response resource")
public record WaterStationResource(
        @Schema(description = "Water station identifier", example = "1")
        Long id,

        @Schema(description = "Unique station code", example = "AF-310001")
        String stationCode,

        @Schema(description = "Station location code", example = "ICA01")
        String locationCode,

        @Schema(description = "Available water volume for reservations")
        WaterVolumeResource availableVolume,

        @Schema(description = "Currently active supply order identifier (nullable)", example = "null")
        Long activeOrderId,

        @Schema(description = "Computed availability status", example = "AVAILABLE")
        StationStatus stationStatus
) {
}