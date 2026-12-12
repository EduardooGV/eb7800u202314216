package com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations;

/**
 * Enumeration representing the lifecycle statuses of an irrigation water supply order.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public enum OrderStatus {
    /**
     * The supply order has been validated and registered.
     */
    PENDING,

    /**
     * The supply order has been fulfilled.
     */
    COMPLETED,

    /**
     * The supply order has been cancelled.
     */
    CANCELLED,

    /**
     * The supply order was rejected and not persisted.
     */
    REJECTED
}