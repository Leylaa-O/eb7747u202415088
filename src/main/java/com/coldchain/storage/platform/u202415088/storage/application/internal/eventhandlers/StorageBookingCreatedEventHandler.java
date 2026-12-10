package com.coldchain.storage.platform.u202415088.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202415088.storage.domain.model.events.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202415088.storage.domain.repositories.ColdRoomRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Objects;

@Service("inspectionsStorageBookingCreatedEventHandler")
public class StorageBookingCreatedEventHandler {
    private final ApplicationEventPublisher eventPublisher;

    public StorageBookingCreatedEventHandler(ApplicationEventPublisher eventPublisher,
                                             ColdRoomRepository coldRoomRepository) {
        this.eventPublisher = eventPublisher;
        this.coldRoomRepository = coldRoomRepository;
    }

    @EventListener
    public void on(StorageBookingCreatedEvent event) {
        eventPublisher.publishEvent(
                new StorageBookingCreatedEvent(
                        event.bookingId(),
                        event.getRequestedCapacity(),
                        event.getRequestedAt()
                ));
    }

    private final ColdRoomRepository coldRoomRepository;

    public StorageBookingCreatedEventHandler(
            ColdRoomRepository coldRoomRepository) {
        this.coldRoomRepository = coldRoomRepository;
    }

    @TransactionalEventListener
    public void on(StorageBookingCreatedEvent event) {

        var room = coldRoomRepository

        room.assignBooking(
                event.bookingId(),
                event.requestedCapacity());

        coldRoomRepository.save(room);
    }
}
