package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.mappers;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.stereotype.Component;

/**
 * Bidirectional mapper between {@link WaterStation} domain aggregates
 * and {@link WaterStationPersistenceEntity} JPA entities.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
public class WaterStationPersistenceMapper {

    /**
     * Converts a persistence entity into a {@link WaterStation} domain aggregate.
     *
     * @param entity the JPA persistence entity
     * @return the reconstituted {@link WaterStation} aggregate
     */
    public WaterStation toDomain(WaterStationPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        WaterVolume availableVolume = new WaterVolume(entity.getAvailableAmount(), entity.getAvailableUnit());
        return new WaterStation(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                availableVolume,
                entity.getActiveOrderId()
        );
    }

    /**
     * Converts a {@link WaterStation} domain aggregate into a {@link WaterStationPersistenceEntity},
     * preserving the optimistic locking version captured during the original read.
     *
     * @param domain  the domain aggregate
     * @param version the original persistence version read from the database (nullable for new entities)
     * @return the populated {@link WaterStationPersistenceEntity}
     */
    public WaterStationPersistenceEntity toEntity(WaterStation domain, Long version) {
        if (domain == null) {
            return null;
        }
        return WaterStationPersistenceEntity.builder()
                .id(domain.getId())
                .stationCode(domain.getStationCode())
                .locationCode(domain.getLocationCode())
                .availableAmount(domain.getAvailableVolume().amount())
                .availableUnit(domain.getAvailableVolume().unit())
                .activeOrderId(domain.getActiveOrderId())
                .version(version)
                .build();
    }
}