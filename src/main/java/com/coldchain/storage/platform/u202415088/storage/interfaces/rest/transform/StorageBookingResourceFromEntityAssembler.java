package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.StorageBookingResource;

public class StorageBookingResourceFromEntityAssembler {
    public static StorageBookingResource toResourceFromEntity(StorageBooking entity) {
        return new StorageBookingResource(entity.getId(), entity.getCustomerCode(),
                entity.getRequestedCapacity(), entity.getBookingStatus(), entity.getRequestedAt());
    }
}