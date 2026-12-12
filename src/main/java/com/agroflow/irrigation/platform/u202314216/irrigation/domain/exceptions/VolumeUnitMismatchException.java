package com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.VolumeUnit;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when the requested volume unit does not match the water station's configured unit.
 * Maps to HTTP 422 Unprocessable Entity.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public class VolumeUnitMismatchException extends DomainException {

    /**
     * Constructs a new {@link VolumeUnitMismatchException} comparing expected and provided units.
     *
     * @param expectedUnit the unit configured on the water station
     * @param actualUnit   the unit requested in the supply order
     */
    public VolumeUnitMismatchException(VolumeUnit expectedUnit, VolumeUnit actualUnit) {
        super("error.waterVolume.unitMismatch", HttpStatus.UNPROCESSABLE_ENTITY, expectedUnit, actualUnit);
    }
}