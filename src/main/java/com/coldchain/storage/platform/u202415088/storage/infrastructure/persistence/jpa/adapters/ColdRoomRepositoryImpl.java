package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202415088.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202415088.storage.domain.repositories.ColdRoomRepository;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {
    private final ColdRoomPersistenceRepository persistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ColdRoomRepositoryImpl(ColdRoomPersistenceRepository persistenceRepository,
                                         DomainEventPublisher domainEventPublisher) {
        this.persistenceRepository = persistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public List<ColdRoom> findAll() {
        return persistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence).toList();
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var room = persistenceRepository.save(ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom));
        var savedRoom = ColdRoomPersistenceAssembler.toDomainFromPersistence(room);
        domainEventPublisher.publishAndClearEvents(coldRoom);
        return savedRoom;
    }
}
