package com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.InvalidSupplyOrderException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations.OrderStatus;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Domain aggregate root representing a water supply reservation order requested by an agricultural farm.
 * Enforces farm code format, strictly positive volume, initial PENDING status, and America/Lima temporal rules.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {

    private static final Pattern FARM_CODE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long stationId;
    private final String farmCode;
    private final WaterVolume requestedVolume;
    private final OrderStatus orderStatus;
    private final LocalDateTime requestedAt;

    /**
     * Creates a new {@link SupplyOrder} initialized in {@link OrderStatus#PENDING} status.
     *
     * @param stationId       positive identifier of the target water station
     * @param farmCode        farm code matching 3 uppercase letters and 3 digits (e.g., {@code AGR456})
     * @param requestedVolume strictly positive water volume requested
     * @param requestedAt     request timestamp not exceeding current time in {@code America/Lima}
     */
    public SupplyOrder(Long stationId, String farmCode, WaterVolume requestedVolume, LocalDateTime requestedAt) {
        this(null, stationId, farmCode, requestedVolume, OrderStatus.PENDING, requestedAt);
    }

    /**
     * Reconstitutes or constructs a {@link SupplyOrder} with all domain attributes.
     *
     * @param id              persistence identifier (nullable before persistence)
     * @param stationId       positive identifier of the target water station
     * @param farmCode        farm code matching {@code ^[A-Z]{3}\d{3}$}
     * @param requestedVolume strictly positive water volume requested
     * @param orderStatus     current lifecycle status of the order
     * @param requestedAt     request timestamp in {@code America/Lima}
     */
    public SupplyOrder(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt
    ) {
        if (stationId == null || stationId <= 0) {
            throw new InvalidSupplyOrderException("error.supplyOrder.stationId.invalid");
        }
        if (farmCode == null || !FARM_CODE_PATTERN.matcher(farmCode).matches()) {
            throw new InvalidSupplyOrderException("error.supplyOrder.farmCode.invalid");
        }
        if (requestedVolume == null || requestedVolume.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidSupplyOrderException("error.supplyOrder.requestedVolume.positive");
        }
        if (orderStatus == null) {
            throw new InvalidSupplyOrderException("error.supplyOrder.orderStatus.required");
        }
        if (requestedAt == null) {
            throw new InvalidSupplyOrderException("error.supplyOrder.requestedAt.required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new InvalidSupplyOrderException("error.supplyOrder.requestedAt.future");
        }

        this.id = id;
        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = orderStatus;
        this.requestedAt = requestedAt;
    }

    /**
     * Registers a {@link SupplyOrderCreatedEvent} once the order has been persisted with a generated ID.
     *
     * @return the created {@link SupplyOrderCreatedEvent}
     */
    public SupplyOrderCreatedEvent registerCreatedEvent() {
        if (this.id == null || this.id <= 0) {
            throw new InvalidSupplyOrderException("error.supplyOrder.id.invalid");
        }
        SupplyOrderCreatedEvent event = new SupplyOrderCreatedEvent(
                this.stationId,
                this.id,
                this.requestedVolume,
                this.requestedAt
        );
        registerEvent(event);
        return event;
    }
}