package com.agroflow.irrigation.platform.u202314216.shared.interfaces.rest.handlers;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Global REST exception handler translating domain, validation, and concurrency exceptions
 * into localized HTTP error responses according to {@code Accept-Language}.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");
    private final MessageSource messageSource;

    /**
     * Handles all {@link DomainException} subclasses using their associated HTTP status and i18n key.
     *
     * @param ex the thrown domain exception
     * @return a localized error response with the domain-specific HTTP status
     */
    @ExceptionHandler(DomainException.class)
    public ResponseEntity> handleDomainException(DomainException ex) {
        String message = resolveMessage(ex.getMessage(), ex.getArgs());
        return buildResponse(ex.getStatus(), message);
    }

    /**
     * Handles JPA optimistic locking conflicts and maps them to HTTP 409 Conflict.
     *
     * @param ex the optimistic locking failure exception
     * @return a localized HTTP 409 error response
     */
    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity> handleOptimisticLockingFailure(OptimisticLockingFailureException ex) {
        String message = resolveMessage("error.concurrency.conflict");
        return buildResponse(HttpStatus.CONFLICT, message);
    }

    /**
     * Handles Bean Validation failures and malformed JSON/date payloads as HTTP 400 Bad Request.
     *
     * @param ex the validation or message parsing exception
     * @return a localized HTTP 400 error response
     */
    @ExceptionHandler({
            MethodArgumentNotValidException.class,
            HttpMessageNotReadableException.class,
            IllegalArgumentException.class
    })
    public ResponseEntity> handleBadRequestExceptions(Exception ex) {
        String message = resolveMessage("error.validation.invalidRequest");
        return buildResponse(HttpStatus.BAD_REQUEST, message);
    }

    private String resolveMessage(String key, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage(key, args, key, locale);
    }

    private ResponseEntity> buildResponse(HttpStatus status, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now(LIMA_ZONE));
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }
}