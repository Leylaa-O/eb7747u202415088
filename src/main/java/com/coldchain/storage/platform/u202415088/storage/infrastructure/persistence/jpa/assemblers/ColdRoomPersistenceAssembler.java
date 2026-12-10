package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.entities.ColdRoomPersistenceEntity;

public class ColdRoomPersistenceAssembler {
    public ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomPersistenceEntity entity) {
        if (entity == null) return null;
        return ColdRoom.reconstitute(entity.getId(), entity.getRoomCode(),
                entity.getLocationCode(), new StorageCapacity(entity.getStorageCapacity().amount(),
                        entity.getStorageCapacity().unit()),entity.getActiveBookingId());
    }

    public static ColdRoomPersistenceEntity toPersistenceFromDomain(ColdRoom room) {
        if (room == null) return null;
        var entity = new ColdRoomPersistenceEntity();
        if (room.getId() != null) entity.setId(room.getId());
        entity.setRoomCode(room.getRoomCode());
        entity.setLocationCode(room.getLocationCode());
        entity.setStorageCapacity(room.getAvailableCapacity());
        entity.setActiveBookingId(room.getActiveBookingId());
        return entity;
    }

}
