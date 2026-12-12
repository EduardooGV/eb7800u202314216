package com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a water station is not eligible to accept a new supply order.
 * Maps to HTTP 409 Conflict.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public class WaterStationUnavailableException extends DomainException {

    /**
     * Constructs a new {@link WaterStationUnavailableException} for the given station code.
     *
     * @param stationCode the business code of the unavailable water station
     */
    public WaterStationUnavailableException(String stationCode) {
        super("error.waterStation.unavailable", HttpStatus.CONFLICT, stationCode);
    }
}