package com.coldchain.storage.platform.u202415088.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cold_rooms")
@Getter
@Setter
@NoArgsConstructor
public class ColdRoomPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(name = "room_code", nullable = false)
    private String roomCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    private StorageCapacity storageCapacity;

    @Column(name = "active_bookin_id", nullable = false)
    private Long activeBookingId;

}

