package com.electromove.charging.platform.u202211295.shared.infrastructure.persistence.jpa.embeddables;

import com.electromove.charging.platform.u202211295.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EnergyEmbeddable {
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnergyUnit unit;

    public EnergyEmbeddable(BigDecimal amount, EnergyUnit unit) {
        this.amount = amount;
        this.unit = unit;
    }
}
