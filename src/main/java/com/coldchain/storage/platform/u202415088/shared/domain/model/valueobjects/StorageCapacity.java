package com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects;

public record StorageCapacity(Double amount, String unit) {
    public StorageCapacity {
        if (amount == null || amount <= 0.0) {
            throw new IllegalArgumentException("amount cannot be null or less than 0.0");
        }
        if (unit == null || unit.isBlank()) {
            throw new IllegalArgumentException("unit cannot be null or blank");

        }
    }
}
