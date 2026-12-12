package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.adapters;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities.SupplyOrderPersistenceEntity;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.mappers.SupplyOrderPersistenceMapper;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.repositories.SupplyOrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Persistence adapter implementing {@link SupplyOrderRepository} via Spring Data JPA.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
@RequiredArgsConstructor
public class SupplyOrderPersistenceAdapter implements SupplyOrderRepository {

    private final SupplyOrderJpaRepository jpaRepository;
    private final SupplyOrderPersistenceMapper mapper;

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        SupplyOrderPersistenceEntity entity = mapper.toEntity(supplyOrder);
        SupplyOrderPersistenceEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<SupplyOrder> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<SupplyOrder> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }
}