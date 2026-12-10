package com.coldchain.storage.platform.u202415088.storage.application.commands;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;

import java.time.LocalDateTime;

public record CreateStorageBookingCommand(
        String customerCode,
        StorageCapacity requestedCapacity,
        BookingStatus bookingStatus,
        LocalDateTime requestedAt
) {
    public CreateStorageBookingCommand {
        if (customerCode == null) throw new IllegalArgumentException("customerCode cannot be null");
        if (requestedCapacity == null) throw new IllegalArgumentException("requestedCapacity cannot be null");
        if (bookingStatus == null) throw new IllegalArgumentException("bookingStatus cannot be null");
        if (requestedAt == null) throw new IllegalArgumentException("requestedAt cannot be null");
    }
}
/*
private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;**/
