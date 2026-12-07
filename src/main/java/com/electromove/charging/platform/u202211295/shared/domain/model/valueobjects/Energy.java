package com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record Energy(BigDecimal amount, EnergyUnit unit) {
    private static final int MAX_SCALE = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    public Energy {
        if (amount == null) {
            throw new IllegalArgumentException("Energy amount is required");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Energy unit is required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Energy amount must not be negative");
        }
        if (amount.stripTrailingZeros().scale() > MAX_SCALE) {
            throw new IllegalArgumentException("Energy amount must have at most two decimal places");
        }
        if (amount.precision() - amount.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Energy amount exceeds the maximum allowed value");
        }
    }

    public Energy subtract(Energy other) {
        if (other == null) {
            throw new IllegalArgumentException("Energy to subtract is required");
        }
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("Energy units must match");
        }
        var result = amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Insufficient available energy");
        }
        return new Energy(result, unit);
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnitAs(Energy other) {
        return other != null && unit == other.unit;
    }

    public boolean isGreaterThan(Energy other) {
        return amount.compareTo(other.amount) > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Energy other)) return false;
        return amount.compareTo(other.amount) == 0 && unit == other.unit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
