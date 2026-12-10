package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.CreateStorageBookingResource;

public class CreateStorageBookingCommandFromResourceAssembler {
    public static CreateStorageBookingCommand toCommandFromResource(CreateStorageBookingResource resource) {
        return new CreateStorageBookingCommand(
                resource.customerCode(),
                new StorageCapacity(resource.requestedCapacityAmount(),
                        resource.requestedCapacityUnit()),
                BookingStatus.fromValue(resource.bookingStatus()),
                resource.requestedAt());
    }
}