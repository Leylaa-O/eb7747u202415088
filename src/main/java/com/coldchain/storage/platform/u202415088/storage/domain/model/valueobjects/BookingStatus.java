package com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects;

import java.util.Arrays;

public enum BookingStatus {
    PENDING,
    COMPLETED,
    CANCELLED,
    REJECTED;

    public static BookingStatus fromValue(String value) {
        if (value == null || value.isBlank()) throw new IllegalArgumentException("state cannot be null or blank");
        return Arrays.stream(values())
                .filter(state -> state.name().equalsIgnoreCase(value.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported state: %s".formatted(value)));
    }
}
