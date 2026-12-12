package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.mappers;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities.SupplyOrderPersistenceEntity;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.stereotype.Component;

/**
 * Bidirectional mapper between {@link SupplyOrder} domain aggregates
 * and {@link SupplyOrderPersistenceEntity} JPA entities.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
public class SupplyOrderPersistenceMapper {

    /**
     * Converts a JPA persistence entity into a {@link SupplyOrder} domain aggregate.
     *
     * @param entity the JPA persistence entity
     * @return the reconstituted {@link SupplyOrder} domain aggregate
     */
    public SupplyOrder toDomain(SupplyOrderPersistenceEntity entity) {
        if (entity == null) {
            return null;
        }
        WaterVolume requestedVolume = new WaterVolume(entity.getRequestedAmount(), entity.getRequestedUnit());
        return new SupplyOrder(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                requestedVolume,
                entity.getOrderStatus(),
                entity.getRequestedAt()
        );
    }

    /**
     * Converts a {@link SupplyOrder} domain aggregate into a {@link SupplyOrderPersistenceEntity}.
     *
     * @param domain the domain aggregate
     * @return the populated {@link SupplyOrderPersistenceEntity}
     */
    public SupplyOrderPersistenceEntity toEntity(SupplyOrder domain) {
        if (domain == null) {
            return null;
        }
        return SupplyOrderPersistenceEntity.builder()
                .id(domain.getId())
                .stationId(domain.getStationId())
                .farmCode(domain.getFarmCode())
                .requestedAmount(domain.getRequestedVolume().amount())
                .requestedUnit(domain.getRequestedVolume().unit())
                .orderStatus(domain.getOrderStatus())
                .requestedAt(domain.getRequestedAt())
                .build();
    }
}