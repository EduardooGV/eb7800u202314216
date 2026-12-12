package com.agroflow.irrigation.platform.u202314216.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;

import java.util.Optional;

/**
 * Application command service contract for handling supply order write operations.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public interface SupplyOrderCommandService {

    /**
     * Validates business rules, persists a new {@link SupplyOrder}, and publishes its creation event.
     *
     * @param command the command containing supply order creation details
     * @return an {@link Optional} containing the persisted {@link SupplyOrder}
     */
    Optional<SupplyOrder> handle(CreateSupplyOrderCommand command);
}