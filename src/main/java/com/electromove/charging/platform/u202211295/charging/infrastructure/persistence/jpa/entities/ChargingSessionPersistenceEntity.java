package com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202211295.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202211295.shared.infrastructure.persistence.jpa.embeddables.EnergyEmbeddable;
import com.electromove.charging.platform.u202211295.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity(name = "ChargingSession")
@Getter
@Setter
@NoArgsConstructor
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_energy_unit", nullable = false))
    })
    private EnergyEmbeddable requestedEnergy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus sessionStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
