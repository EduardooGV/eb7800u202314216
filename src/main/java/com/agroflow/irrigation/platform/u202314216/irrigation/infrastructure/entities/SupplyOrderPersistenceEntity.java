package com.agroflow.irrigation.platform.u202314216.irrigation.infrastructure.entities;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations.OrderStatus;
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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * JPA persistence entity representing a water supply reservation order in the {@code supply_orders} table.
 * Inherits automatic JPA auditing timestamps ({@code createdAt} and {@code updatedAt}).
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "supply_orders")
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "station_id", nullable = false)
    private Long stationId;

    @Column(name = "farm_code", nullable = false, length = 6)
    private String farmCode;

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "requested_unit", nullable = false, length = 10)
    private VolumeUnit requestedUnit;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status", nullable = false, length = 20)
    private OrderStatus orderStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
