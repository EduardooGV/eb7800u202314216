package com.agroflow.irrigation.platform.u202314216.irrigation.application.internal.queryserviceimpl;

import com.agroflow.irrigation.platform.u202314216.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202314216.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.WaterStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of {@link WaterStationQueryService} for querying water station aggregates.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Service
@RequiredArgsConstructor
public class WaterStationQueryServiceImpl implements WaterStationQueryService {

    private final WaterStationRepository waterStationRepository;

    @Override
    @Transactional(readOnly = true)
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }
}