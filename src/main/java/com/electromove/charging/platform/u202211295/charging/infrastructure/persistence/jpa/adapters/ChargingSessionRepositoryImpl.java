package com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202211295.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202211295.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.assemblers.ChargingSessionPersistenceAssembler;
import com.electromove.charging.platform.u202211295.charging.infrastructure.persistence.jpa.repositories.ChargingSessionPersistenceRepository;
import com.electromove.charging.platform.u202211295.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

@Repository
public class ChargingSessionRepositoryImpl implements ChargingSessionRepository {

    private final ChargingSessionPersistenceRepository chargingSessionPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ChargingSessionRepositoryImpl(
            ChargingSessionPersistenceRepository chargingSessionPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.chargingSessionPersistenceRepository = chargingSessionPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public ChargingSession save(ChargingSession chargingSession) {
        var savedEntity = chargingSessionPersistenceRepository.save(
                ChargingSessionPersistenceAssembler.toPersistenceFromDomain(chargingSession));
        chargingSession.markAsCreated(savedEntity.getId());
        domainEventPublisher.publishAndClearEvents(chargingSession);
        return chargingSession;
    }
}
