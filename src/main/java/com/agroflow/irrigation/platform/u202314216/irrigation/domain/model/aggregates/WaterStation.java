package com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202314216.irrigation.domain.exceptions.WaterStationUnavailableException;
import com.agroflow.irrigation.platform.u202314216.irrigation.domain.model.enumerations.StationStatus;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.regex.Pattern;

/**
 * Domain aggregate root representing an irrigation water supply station with a single dispatch point.
 * Manages available water volume reservations and single-order occupancy rules.
 *
 * @author Eduardo Alexander Gorbeña Vargas
 */
@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^AF-\\d{6}$");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    /**
     * Creates a new {@link WaterStation} with no active supply order assigned.
     *
     * @param stationCode     unique business code matching {@code AF-XXXXXX}
     * @param locationCode    geographical location code
     * @param availableVolume initial available water volume
     */
    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume) {
        this(null, stationCode, locationCode, availableVolume, null);
    }

    /**
     * Reconstitutes or constructs a {@link WaterStation} with all domain attributes.
     *
     * @param id              persistence identifier (nullable before persistence)
     * @param stationCode     unique business code matching {@code AF-XXXXXX}
     * @param locationCode    geographical location code
     * @param availableVolume current available water volume
     * @param activeOrderId   currently assigned supply order identifier (nullable)
     */
    public WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume, Long activeOrderId) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new DomainException("error.waterStation.stationCode.invalid", HttpStatus.BAD_REQUEST);
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new DomainException("error.waterStation.locationCode.required", HttpStatus.BAD_REQUEST);
        }
        if (availableVolume == null) {
            throw new DomainException("error.waterStation.availableVolume.required", HttpStatus.BAD_REQUEST);
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeOrderId = activeOrderId;
    }

    /**
     * Computes the current availability status of this water station without persisting it.
     *
     * @return {@link StationStatus#AVAILABLE} if available volume is positive and no active order is assigned;
     *         {@link StationStatus#UNAVAILABLE} otherwise
     */
    public StationStatus getStationStatus() {
        if (availableVolume.amount().compareTo(BigDecimal.ZERO) > 0 && activeOrderId == null) {
            return StationStatus.AVAILABLE;
        }
        return StationStatus.UNAVAILABLE;
    }

    /**
     * Indicates whether this water station can accept a new supply order.
     *
     * @return {@code true} only when {@link #getStationStatus()} is {@link StationStatus#AVAILABLE}
     */
    public boolean isEligibleForSupply() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Validates station eligibility, unit compatibility, and sufficient volume, then reserves
     * the requested volume and locks the dispatch point to the given supply order.
     *
     * @param orderId         identifier of the supply order being assigned
     * @param requestedVolume water volume requested by the order
     * @throws WaterStationUnavailableException if the station is not available (HTTP 409)
     * @throws DomainException                  if inputs are invalid (HTTP 400), units mismatch (HTTP 422),
     *                                          or volume is insufficient (HTTP 422)
     */
    public void assignSupplyOrder(Long orderId, WaterVolume requestedVolume) {
        if (orderId == null || orderId <= 0) {
            throw new DomainException("error.supplyOrder.id.invalid", HttpStatus.BAD_REQUEST);
        }
        if (requestedVolume == null || requestedVolume.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new DomainException("error.supplyOrder.requestedVolume.invalid", HttpStatus.BAD_REQUEST);
        }
        if (!isEligibleForSupply()) {
            throw new WaterStationUnavailableException(this.stationCode);
        }
        this.availableVolume = this.availableVolume.subtract(requestedVolume);
        this.activeOrderId = orderId;
    }
}