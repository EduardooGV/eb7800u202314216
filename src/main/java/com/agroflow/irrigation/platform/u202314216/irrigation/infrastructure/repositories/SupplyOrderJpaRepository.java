package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.repositories;

import com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities.SupplyOrderPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link SupplyOrderPersistenceEntity}.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Repository
public interface SupplyOrderJpaRepository extends JpaRepository<SupplyOrderPersistenceEntity, Long> {
}