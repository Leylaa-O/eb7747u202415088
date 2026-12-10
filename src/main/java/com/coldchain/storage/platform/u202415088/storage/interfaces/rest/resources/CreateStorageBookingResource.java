package com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(name = "CreateStoreBookingRequest", description = "Request payload for registering an Store Booking")
public record CreateStorageBookingResource(
        @Schema(description = "customerCode identifier", example = "3f2b8c1e-5d4a-4b7e-9c3a-1a2b3c4d5e6f")
        String customerCode,
        @Schema(description = "requested Capacity amount", example = "35.41")
        Double requestedCapacityAmount,
        @Schema(description = "requested Capacity unit", example = "KG o TON")
        String requestedCapacityUnit,
        @Schema(description = "Inspection state", example = "FAILED", allowableValues = {"PASSED", "FAILED", "PENDING"})
        String bookingStatus,
        @Schema(description = "requested date and time (not in the future)", example = "2026-10-12T08:30:00")
        LocalDateTime requestedAt
) {
}