package com.coldchain.storage.platform.u202415088.storage.application.internal.queryservices;

import com.coldchain.storage.platform.u202415088.storage.application.queries.GetStorageBookingByIdQuery;
import com.coldchain.storage.platform.u202415088.storage.application.queryservices.StorageBookingQueryService;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.domain.repositories.StorageBookingRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StorageBookingQueryServiceImpl implements StorageBookingQueryService {
    private final StorageBookingRepository storageBookingRepository;

    public StorageBookingQueryServiceImpl(StorageBookingRepository storageBookingRepository) {
        this.storageBookingRepository = storageBookingRepository;
    }

    @Override
    public Optional<StorageBooking> handle(GetStorageBookingByIdQuery query) {
        return storageBookingRepository.findById(query.StorageBookingId());
    }
}
