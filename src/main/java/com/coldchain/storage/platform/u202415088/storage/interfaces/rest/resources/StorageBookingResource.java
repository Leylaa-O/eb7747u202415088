package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(name = "StoreBookingResponse", description = "Store Booking information")
public record StorageBookingResource(
        Long id,
        String customerCode,
        StorageCapacity requestedCapacity,
        BookingStatus bookingStatus,
        LocalDateTime requestedAt
) {
}
