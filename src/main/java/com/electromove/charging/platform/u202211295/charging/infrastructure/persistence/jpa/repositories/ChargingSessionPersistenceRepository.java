package com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargingSessionPersistenceRepository extends JpaRepository<ChargingSessionPersistenceEntity, Long> {
}
