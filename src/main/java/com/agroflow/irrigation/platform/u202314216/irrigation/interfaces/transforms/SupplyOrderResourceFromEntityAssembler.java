package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.WaterVolumeResource;

/**
 * Assembler transforming {@link SupplyOrder} domain aggregates into {@link SupplyOrderResource} DTOs.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public final class SupplyOrderResourceFromEntityAssembler {

    private SupplyOrderResourceFromEntityAssembler() {
    }

    /**
     * Converts a {@link SupplyOrder} aggregate into a {@link SupplyOrderResource}.
     *
     * @param entity the domain aggregate
     * @return the REST response resource
     */
    public static SupplyOrderResource toResourceFromEntity(SupplyOrder entity) {
        WaterVolumeResource volumeResource = new WaterVolumeResource(
                entity.getRequestedVolume().amount(),
                entity.getRequestedVolume().unit()
        );
        return new SupplyOrderResource(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                volumeResource,
                entity.getOrderStatus(),
                entity.getRequestedAt()
        );
    }
}