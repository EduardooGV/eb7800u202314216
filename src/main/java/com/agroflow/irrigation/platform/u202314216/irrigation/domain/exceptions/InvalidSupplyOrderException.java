package com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import org.springframework.http.HttpStatus;

/**
 * Exception thrown when supply order input attributes violate domain validation rules
 * (such as invalid farm code, non-positive volume, or future request timestamp).
 * Maps to HTTP 400 Bad Request.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public class InvalidSupplyOrderException extends DomainException {

    /**
     * Constructs a new {@link InvalidSupplyOrderException} with the given message key and optional arguments.
     *
     * @param messageKey the localization message key
     * @param args       optional formatting arguments
     */
    public InvalidSupplyOrderException(String messageKey, Object... args) {
        super(messageKey, HttpStatus.BAD_REQUEST, args);
    }
}