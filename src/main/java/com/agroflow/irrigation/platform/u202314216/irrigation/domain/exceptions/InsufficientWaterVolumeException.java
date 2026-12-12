package com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;

/**
 * Exception thrown when the requested water volume exceeds the station's available volume.
 * Maps to HTTP 422 Unprocessable Entity.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public class InsufficientWaterVolumeException extends DomainException {

    /**
     * Constructs a new {@link InsufficientWaterVolumeException} detailing requested and available amounts.
     *
     * @param requestedAmount the volume amount requested by the order
     * @param availableAmount the volume amount currently available at the station
     */
    public InsufficientWaterVolumeException(BigDecimal requestedAmount, BigDecimal availableAmount) {
        super("error.waterVolume.insufficient", HttpStatus.UNPROCESSABLE_ENTITY, requestedAmount, availableAmount);
    }
}