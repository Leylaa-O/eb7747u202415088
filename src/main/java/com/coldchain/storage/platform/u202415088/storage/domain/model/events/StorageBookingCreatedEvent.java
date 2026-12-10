package com.coldchain.storage.platform.u202415088.storage.domain.model.events;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(
        Long roomId, Long bookingId, Double requestedCapacity, LocalDateTime requestedAt) {
}
