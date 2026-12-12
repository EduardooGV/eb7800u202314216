package com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Base runtime exception for domain rule violations across bounded contexts.
 * Carries an HTTP status code and optional message arguments for localization.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Getter
public class DomainException extends RuntimeException {

    private final HttpStatus status;
    private final transient Object[] args;

    /**
     * Constructs a new domain exception with a message key, HTTP status, and optional arguments.
     *
     * @param messageKey the localization key or default error message
     * @param status     the HTTP status associated with this domain error
     * @param args       optional arguments used for message formatting
     */
    public DomainException(String messageKey, HttpStatus status, Object... args) {
        super(messageKey);
        this.status = status;
        this.args = args != null ? args : new Object[0];
    }
}