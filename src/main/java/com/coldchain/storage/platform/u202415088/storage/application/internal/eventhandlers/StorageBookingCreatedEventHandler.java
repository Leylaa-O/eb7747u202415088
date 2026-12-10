package com.coldchain.storage.platform.u202415088.storage.application.internal.eventhandlers;

import com.coldchain.storage.platform.u202415088.storage.domain.model.events.StorageBookingCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service("inspectionsStorageBookingCreatedEventHandler")
public class StorageBookingCreatedEventHandler {
    private final ApplicationEventPublisher eventPublisher;

    public StorageBookingCreatedEventHandler(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @EventListener
    public void on(StorageBookingCreatedEvent event) {
        eventPublisher.publishEvent(
                new StorageBookingCreatedEvent(
                        booking.getRoomId(),
                        booking.getId(),
                        booking.getRequestedCapacity(),
                        booking.getRequestedAt()
                ));
    }
}
