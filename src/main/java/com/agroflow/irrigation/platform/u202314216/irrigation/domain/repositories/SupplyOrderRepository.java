package com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;

import java.util.List;
import java.util.Optional;

/**
 * Domain repository port for managing {@link SupplyOrder} aggregates without persistence coupling.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public interface SupplyOrderRepository {

    /**
     * Persists a {@link SupplyOrder} aggregate and returns the saved instance with its generated identifier.
     *
     * @param supplyOrder the order aggregate to persist
     * @return the persisted {@link SupplyOrder}
     */
    SupplyOrder save(SupplyOrder supplyOrder);

    /**
     * Retrieves a supply order by its unique identifier.
     *
     * @param id the supply order identifier
     * @return an {@link Optional} containing the matching {@link SupplyOrder}, or empty if not found
     */
    Optional<SupplyOrder> findById(Long id);

    /**
     * Retrieves all registered supply orders.
     *
     * @return list of all {@link SupplyOrder} aggregates
     */
    List<SupplyOrder> findAll();
}