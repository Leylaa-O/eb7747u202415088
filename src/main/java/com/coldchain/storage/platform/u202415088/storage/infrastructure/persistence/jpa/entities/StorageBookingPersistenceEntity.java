package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "storage_bookings")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(name = "customer_code", nullable = false)
    private String customerCode;

    @Embedded
    private StorageCapacity storageCapacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;

}

