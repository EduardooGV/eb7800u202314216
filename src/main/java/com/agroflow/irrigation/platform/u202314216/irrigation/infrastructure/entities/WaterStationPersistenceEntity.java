package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.VolumeUnit;
import com.agroflow.irrigation.platform.u202314216.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA persistence entity representing a water supply station in the {@code water_stations} table.
 * Includes optimistic locking via {@link Version} and JPA auditing timestamps.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "water_stations")
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_code", nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false, length = 50)
    private String locationCode;

    @Column(name = "available_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_unit", nullable = false, length = 10)
    private VolumeUnit availableUnit;

    @Column(name = "active_order_id")
    private Long activeOrderId;

    @Version
    @Column(name = "version")
    private Long version;
}