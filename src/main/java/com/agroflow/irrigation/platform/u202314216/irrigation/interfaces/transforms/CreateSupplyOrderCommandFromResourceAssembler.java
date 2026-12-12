package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.InvalidSupplyOrderException;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.CreateSupplyOrderResource;

/**
 * Assembler transforming {@link CreateSupplyOrderResource} REST payloads into {@link CreateSupplyOrderCommand}.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public final class CreateSupplyOrderCommandFromResourceAssembler {

    private CreateSupplyOrderCommandFromResourceAssembler() {
    }

    /**
     * Converts a {@link CreateSupplyOrderResource} into a {@link CreateSupplyOrderCommand}.
     *
     * @param resource the incoming REST request resource
     * @return the corresponding {@link CreateSupplyOrderCommand}
     */
    public static CreateSupplyOrderCommand toCommandFromResource(CreateSupplyOrderResource resource) {
        if (resource == null || resource.requestedVolume() == null) {
            throw new InvalidSupplyOrderException("error.supplyOrder.requestedVolume.positive");
        }
        return new CreateSupplyOrderCommand(
                resource.stationId(),
                resource.farmCode(),
                resource.requestedVolume().amount(),
                resource.requestedVolume().unit(),
                resource.requestedAt()
        );
    }
}