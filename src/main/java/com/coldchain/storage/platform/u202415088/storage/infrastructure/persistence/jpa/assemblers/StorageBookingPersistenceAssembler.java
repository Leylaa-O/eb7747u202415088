package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.entities.StorageBookingPersistenceEntity;

public class StorageBookingPersistenceAssembler {
    public StorageBookingPersistenceAssembler() {
    }

    public static StorageBooking toDomainFromPersistence(StorageBookingPersistenceEntity entity) {
        if (entity == null) return null;
        return StorageBooking.reconstitute(entity.getId(),
                entity.getCustomerCode(),
                new StorageCapacity(entity.getStorageCapacity().amount(), entity.getStorageCapacity().unit()),
                entity.getBookingStatus(), entity.getRequestedAt());
    }

    public static StorageBookingPersistenceEntity toPersistenceFromDomain(StorageBooking storage) {
        if (storage == null) return null;
        var entity = new StorageBookingPersistenceEntity();
        if (storage.getId() != null) entity.setId(storage.getId());
        entity.setCustomerCode(storage.getCustomerCode());
        entity.setStorageCapacity(new StorageCapacity(storage.getRequestedCapacity().amount(), storage.getRequestedCapacity().unit()));
        entity.setBookingStatus(storage.getBookingStatus());
        entity.setRequestedAt(storage.getRequestedAt());
        return entity;
    }
}