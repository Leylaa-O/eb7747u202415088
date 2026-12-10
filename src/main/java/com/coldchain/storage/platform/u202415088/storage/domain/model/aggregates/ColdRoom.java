package com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202415088.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202415088.storage.domain.model.valueobjects.RoomStatus;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {
    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        this.roomCode = Objects.requireNonNull(roomCode, "roomCode is required");
        this.locationCode = Objects.requireNonNull(locationCode, "locationCode is required");
        this.availableCapacity = Objects.requireNonNull(availableCapacity, "availableCapacity is required");
        this.activeBookingId = activeBookingId;
    }

    public static ColdRoom reconstitute(Long id, String roomCode, String locationCode, StorageCapacity availableCapacity, Long activeBookingId) {
        var coldRoom = new ColdRoom(roomCode, locationCode, new StorageCapacity(availableCapacity.amount(), availableCapacity.unit()), activeBookingId);
        coldRoom.id = id;
        return coldRoom;
    }

    public RoomStatus getRoomStatus() {
        return availableCapacity.amount().compareTo(BigDecimal.ZERO) > 0
                && activeBookingId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }
}

/*
 * : id (Long, PK), roomCode (String, obligatorio, único, formato CC
 * XXXXXX, donde X representa 6 dígitos), locationCode (String, obligatorio), availableCapacity
 * (StorageCapacity, obligatorio, amount >= 0.00, unit: KG o TON), activeBookingId (Long, nullable,
 * inicialmente nulo).
 * */
