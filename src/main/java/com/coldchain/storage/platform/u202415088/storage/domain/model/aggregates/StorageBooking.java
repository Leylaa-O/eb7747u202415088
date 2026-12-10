package com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202415088.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {
    private Long id;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

    public StorageBooking(String customerCode, StorageCapacity requestedCapacity, BookingStatus bookingStatus, LocalDateTime requestedAt) {
        this.customerCode = Objects.requireNonNull(customerCode,"customerCode is required");
        this.requestedCapacity = Objects.requireNonNull(requestedCapacity,"requestedCapacity customerCode is required");
        this.bookingStatus = Objects.requireNonNull(bookingStatus,"bookingStatus customerCode is required");
        this.requestedAt = Objects.requireNonNull(requestedAt,"requestedAt customerCode is required");
    }

    public static StorageBooking reconstitute(Long id, String customerCode, StorageCapacity requestedCapacity,
                                              BookingStatus bookingStatus, LocalDateTime requestedAt) {
        var storageBooking = new StorageBooking(customerCode, requestedCapacity, bookingStatus, requestedAt);
        storageBooking.id = id;
        return storageBooking;
    }
}

/**
 *  id (Long, PK), roomId (Long, obligatorio, positivo),
 * customerCode (String, obligatorio, formato académico: 3 letras mayúsculas y 3 dígitos, sin espacios ni
 * guiones, ej. CLI782), requestedCapacity (StorageCapacity, obligatorio, amount > 0.00), bookingStatus
 * (BookingStatus, obligatorio, inicialmente PENDING), requestedAt (LocalDateTime, obligatorio, no
 * mayor a la fecha y hora actual).
 *
 * */