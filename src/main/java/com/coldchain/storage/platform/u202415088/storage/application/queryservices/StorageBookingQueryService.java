package com.coldchain.storage.platform.u202415088.storage.application.queryservices;

import com.coldchain.storage.platform.u202415088.storage.application.queries.GetStorageBookingByIdQuery;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;

import java.util.Optional;

public interface StorageBookingQueryService {
    Optional<StorageBooking> handle(GetStorageBookingByIdQuery query);
}
