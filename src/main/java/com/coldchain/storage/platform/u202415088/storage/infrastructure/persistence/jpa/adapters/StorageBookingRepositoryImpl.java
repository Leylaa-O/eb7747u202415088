package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202415088.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.domain.repositories.StorageBookingRepository;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;

import java.time.LocalDate;
import java.util.Optional;

public class StorageBookingRepositoryImpl implements StorageBookingRepository {
    private final StorageBookingPersistenceRepository persistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingRepositoryImpl(StorageBookingPersistenceRepository persistenceRepository,
                                          DomainEventPublisher domainEventPublisher) {
        this.persistenceRepository = persistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<StorageBooking> findById(Long id) {
        return persistenceRepository.findById(id).map(StorageBookingPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        var saved = persistenceRepository.save(StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking));
        var savedRecord = StorageBookingPersistenceAssembler.toDomainFromPersistence(saved);
        domainEventPublisher.publishAndClearEvents(storageBooking);
        return savedRecord;
    }
}
