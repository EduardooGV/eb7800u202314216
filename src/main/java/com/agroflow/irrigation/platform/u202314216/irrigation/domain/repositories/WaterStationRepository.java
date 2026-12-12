package com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository port for managing {@link WaterStation} aggregates without persistence coupling.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public interface WaterStationRepository {

    /**
     * Retrieves a water station by its unique identifier.
     *
     * @param id the water station identifier
     * @return an {@link Optional} containing the matching {@link WaterStation}, or empty if not found
     */
    Optional<WaterStation> findById(Long id);

    /**
     * Retrieves all registered water stations.
     *
     * @return list of all {@link WaterStation} aggregates
     */
    List<WaterStation> findAll();

    /**
     * Persists a new or updated {@link WaterStation} aggregate.
     *
     * @param waterStation the aggregate to save
     * @return the persisted {@link WaterStation} aggregate
     */
    WaterStation save(WaterStation waterStation);

    /**
     * Returns the total number of persisted water stations.
     *
     * @return total count of water stations
     */
    long count();
}