package com.coldchain.storage.platform.u202415088.storage.application.queries;

public record GetStorageBookingByIdQuery(Long StorageBookingId) {
    public GetStorageBookingByIdQuery {
        if (StorageBookingId == null)
            throw new IllegalArgumentException("inspectionRecordId cannot be null");
    }
}
