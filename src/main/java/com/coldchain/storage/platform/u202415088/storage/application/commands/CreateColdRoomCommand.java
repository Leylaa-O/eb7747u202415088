package com.coldchain.storage.platform.u202415088.storage.application.commands;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;

public record CreateColdRoomCommand(
        String roomCode,
        String locationCode,
        StorageCapacity availableCapacity,
        Long activeBookingId
) {
    public CreateColdRoomCommand {
        if (roomCode == null) throw new IllegalArgumentException("roomCode cannot be null");
        if (locationCode == null) throw new IllegalArgumentException("locationCode cannot be null");
        if (availableCapacity == null) throw new IllegalArgumentException("availableCapacity cannot be null");
        if (activeBookingId == null) throw new IllegalArgumentException("activeBookingId cannot be null");
    }
}
