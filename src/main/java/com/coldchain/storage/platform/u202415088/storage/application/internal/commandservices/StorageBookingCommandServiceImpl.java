package com.coldchain.storage.platform.u202415088.storage.application.internal.commandservices;

import com.coldchain.storage.platform.u202415088.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202415088.shared.application.result.Result;
import com.coldchain.storage.platform.u202415088.storage.application.commands.CreateStorageBookingCommand;
import com.coldchain.storage.platform.u202415088.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202415088.storage.domain.repositories.StorageBookingRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class StorageBookingCommandServiceImpl implements StorageBookingCommandService {
    private final StorageBookingRepository storageBookingRepository;
    private final ApplicationEventPublisher publisher;

    public StorageBookingCommandServiceImpl(StorageBookingRepository storageBookingRepository,
                                            ApplicationEventPublisher applicationEventPublisher) {
        this.storageBookingRepository = storageBookingRepository;
        this.publisher = applicationEventPublisher;
    }
    
    @Override
    public Result<Long, ApplicationError> handle(CreateStorageBookingCommand command) {
        try {
            var storageBooking = new StorageBooking(command.customerCode(), command.requestedCapacity(),
                    command.bookingStatus(), command.requestedAt());

            return Result.success(storageBookingRepository.save(storageBooking).getId());

            storageBooking = storageBookingRepository.save(storageBooking);

            publisher.publishEvent(
                    new StorageBookingCreatedEvent(
                            storageBooking.getCustomerCode(),
                            storageBooking.getId(),
                            storageBooking.getRequestedCapacity(),
                            storageBooking.getRequestedAt()
                    )
            );

            return Result.success(storageBooking.getId());
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("inspection-record", e.getMessage()));
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-inspection-record", e.getMessage()));
        }
    }
}