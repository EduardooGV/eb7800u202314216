package com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations;

/**
 * Enumeration representing the computed operational availability status of a water station.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public enum StationStatus {
    /**
     * The water station has positive available volume and no active supply order assigned.
     */
    AVAILABLE,

    /**
     * The water station has zero available volume or currently has an active supply order assigned.
     */
    UNAVAILABLE
}