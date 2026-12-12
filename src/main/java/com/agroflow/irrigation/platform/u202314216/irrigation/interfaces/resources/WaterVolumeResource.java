package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.VolumeUnit;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * REST resource representation of a water volume value object.
 *
 * @param amount numeric volume amount
 * @param unit   measurement unit ({@code M3} or {@code L})
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Schema(description = "Water volume representation containing numeric amount and measurement unit")
public record WaterVolumeResource(
        @Schema(description = "Numeric water volume amount", example = "25.50")
        @NotNull
        BigDecimal amount,

        @Schema(description = "Water volume measurement unit (M3 or L)", example = "M3")
        @NotNull
        VolumeUnit unit
) {
}