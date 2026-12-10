package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources;

import com.coldchain.storage.platform.u202415088.shared.domain.model.valueobjects.StorageCapacity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(name = "ColdRoomResponse", description = "ColdRoom information")
public record ColdRoomResource(
        Long id,
        String roomCode,
        String locationCode,
        Double availableCapacityAmount,
        String availableCapacityUnit,
        Long activeBookingId
) {

}
