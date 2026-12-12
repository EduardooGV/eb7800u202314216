package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.adapters;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.mappers.WaterStationPersistenceMapper;
import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.repositories.WaterStationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Persistence adapter implementing {@link WaterStationRepository} via Spring Data JPA.
 * Preserves the original optimistic locking version read per thread so concurrent modifications
 * are never silently overwritten and instead trigger optimistic locking conflicts.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Component
@RequiredArgsConstructor
public class WaterStationPersistenceAdapter implements WaterStationRepository {

    private final WaterStationJpaRepository jpaRepository;
    private final WaterStationPersistenceMapper mapper;
    private final ThreadLocal> readVersions = ThreadLocal.withInitial(HashMap::new);

    @Override
    public Optional<WaterStation> findById(Long id) {
        return jpaRepository.findById(id).map(entity -> {
            if (entity.getId() != null && entity.getVersion() != null) {
                readVersions.get().put(entity.getId(), entity.getVersion());
            }
            return mapper.toDomain(entity);
        });
    }

    @Override
    public List<WaterStation> findAll() {
        return jpaRepository.findAll().stream()
                .map(entity -> {
                    if (entity.getId() != null && entity.getVersion() != null) {
                        readVersions.get().put(entity.getId(), entity.getVersion());
                    }
                    return mapper.toDomain(entity);
                })
                .toList();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        Long originalVersion = waterStation.getId() != null
                ? readVersions.get().get(waterStation.getId())
                : null;
        WaterStationPersistenceEntity entity = mapper.toEntity(waterStation, originalVersion);
        WaterStationPersistenceEntity saved = jpaRepository.save(entity);
        if (saved.getId() != null && saved.getVersion() != null) {
            readVersions.get().put(saved.getId(), saved.getVersion());
        }
        return mapper.toDomain(saved);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }
}