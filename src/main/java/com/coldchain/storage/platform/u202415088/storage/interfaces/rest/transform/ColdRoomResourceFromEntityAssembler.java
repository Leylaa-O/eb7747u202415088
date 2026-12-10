package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.ColdRoomResource;

public class ColdRoomResourceFromEntityAssembler {
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(entity.getId(), entity.getRoomCode(),
                entity.getLocationCode(),
                entity.getAvailableCapacity().amount(), entity.getAvailableCapacity().unit(),
                entity.getActiveBookingId());
    }
}

/*
*String roomCode,
        String locationCode,
        StorageCapacity availableCapacity,
        Long activeBookingId
 */