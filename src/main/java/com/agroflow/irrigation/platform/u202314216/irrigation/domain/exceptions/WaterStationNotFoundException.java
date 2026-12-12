package com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when a requested water station cannot be found by its identifier.
 * Maps to HTTP 404 Not Found.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public class WaterStationNotFoundException extends DomainException {

    /**
     * Constructs a new {@link WaterStationNotFoundException} for the given station identifier.
     *
     * @param stationId the identifier of the non-existent water station
     */
    public WaterStationNotFoundException(Long stationId) {
        super("error.waterStation.notFound", HttpStatus.NOT_FOUND, stationId);
    }
}