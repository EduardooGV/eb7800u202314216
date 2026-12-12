package com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.transforms;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202314216.irrigation.interfaces.resources.WaterVolumeResource;

/**
 * Assembler transforming {@link WaterStation} domain aggregates into {@link WaterStationResource} DTOs.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public final class WaterStationResourceFromEntityAssembler {

    private WaterStationResourceFromEntityAssembler() {
    }

    /**
     * Converts a {@link WaterStation} aggregate into a {@link WaterStationResource}.
     *
     * @param entity the domain aggregate
     * @return the REST response resource including computed {@code stationStatus}
     */
    public static WaterStationResource toResourceFromEntity(WaterStation entity) {
        WaterVolumeResource volumeResource = new WaterVolumeResource(
                entity.getAvailableVolume().amount(),
                entity.getAvailableVolume().unit()
        );
        return new WaterStationResource(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                volumeResource,
                entity.getActiveOrderId(),
                entity.getStationStatus()
        );
    }
}