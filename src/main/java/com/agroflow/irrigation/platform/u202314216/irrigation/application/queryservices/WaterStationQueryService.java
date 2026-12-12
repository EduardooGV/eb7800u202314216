package com.agroflow.irrigation.platform.u202314216.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;

/**
 * Application query service contract for handling water station read operations.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
public interface WaterStationQueryService {

    /**
     * Retrieves all water stations along with their computed availability statuses.
     *
     * @param query the query object
     * @return list of all {@link WaterStation} aggregates
     */
    List<WaterStation> handle(GetAllWaterStationsQuery query);
}