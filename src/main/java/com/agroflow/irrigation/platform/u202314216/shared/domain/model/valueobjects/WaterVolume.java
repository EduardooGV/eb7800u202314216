package com.agroflow.irrigation.platform.u202314216.shared.domain.model.valueobjects;

import com.agroflow.irrigation.platform.u202314216.shared.domain.model.exceptions.DomainException;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Immutable value object representing a non-negative water volume with a specific measurement unit.
 * Supports exact DECIMAL(15,2) representation and scale-independent equality.
 *
 * @param amount the numeric volume amount, non-negative and representable in DECIMAL(15,2)
 * @param unit   the measurement unit ({@link VolumeUnit#M3} or {@link VolumeUnit#L})
 * @author Eduardo Alexander Gorbeña Vargas
 */
public record WaterVolume(BigDecimal amount, VolumeUnit unit) {

    private static final BigDecimal MAX_DECIMAL_15_2 = new BigDecimal("9999999999999.99");

    /**
     * Validates invariants upon construction of a {@link WaterVolume} instance.
     *
     * @param amount the numeric volume amount
     * @param unit   the measurement unit
     */
    public WaterVolume {
        if (amount == null) {
            throw new DomainException("error.waterVolume.amount.required", HttpStatus.BAD_REQUEST);
        }
        if (unit == null) {
            throw new DomainException("error.waterVolume.unit.required", HttpStatus.BAD_REQUEST);
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new DomainException("error.waterVolume.amount.negative", HttpStatus.BAD_REQUEST);
        }
        BigDecimal normalized = amount.stripTrailingZeros();
        if (normalized.scale() > 2) {
            throw new DomainException("error.waterVolume.amount.scale", HttpStatus.BAD_REQUEST);
        }
        if (amount.compareTo(MAX_DECIMAL_15_2) > 0) {
            throw new DomainException("error.waterVolume.amount.overflow", HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Subtracts another {@link WaterVolume} from this instance and returns a new {@link WaterVolume}.
     * Rejects mismatched units or negative resulting amounts.
     *
     * @param other the volume to subtract
     * @return a new {@link WaterVolume} with the remaining amount and the same unit
     * @throws DomainException if {@code other} is null (400), units differ (422), or result is negative (422)
     */
    public WaterVolume subtract(WaterVolume other) {
        if (other == null) {
            throw new DomainException("error.waterVolume.other.required", HttpStatus.BAD_REQUEST);
        }
        if (this.unit != other.unit) {
            throw new DomainException("error.waterVolume.unitMismatch", HttpStatus.UNPROCESSABLE_ENTITY, this.unit, other.unit);
        }
        if (this.amount.compareTo(other.amount) < 0) {
            throw new DomainException("error.waterVolume.insufficient", HttpStatus.UNPROCESSABLE_ENTITY, other.amount, this.amount);
        }
        BigDecimal remaining = this.amount.subtract(other.amount).setScale(2, RoundingMode.UNNECESSARY);
        return new WaterVolume(remaining, this.unit);
    }

    /**
     * Compares two {@link WaterVolume} instances for equivalence based on numeric value and unit,
     * ignoring differences in decimal scale.
     *
     * @param o the object to compare with
     * @return {@code true} if both represent the same numeric amount and unit; {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WaterVolume that)) return false;
        return unit == that.unit && amount.compareTo(that.amount) == 0;
    }

    /**
     * Computes a scale-independent hash code consistent with {@link #equals(Object)}.
     *
     * @return the hash code based on canonical numeric amount and unit
     */
    @Override
    public int hashCode() {
        BigDecimal canonicalAmount = amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : amount.stripTrailingZeros();
        return Objects.hash(canonicalAmount, unit);
    }
}