package com.coldchain.storage.platform.u202415088.storage.interfaces.rest;

import com.coldchain.storage.platform.u202415088.shared.application.result.ApplicationError;
import com.coldchain.storage.platform.u202415088.shared.application.result.Result;
import com.coldchain.storage.platform.u202415088.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.coldchain.storage.platform.u202415088.storage.application.commandservices.StorageBookingCommandService;
import com.coldchain.storage.platform.u202415088.storage.application.queries.GetStorageBookingByIdQuery;
import com.coldchain.storage.platform.u202415088.storage.application.queryservices.StorageBookingQueryService;
import com.coldchain.storage.platform.u202415088.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.CreateStorageBookingResource;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.StorageBookingResource;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform.CreateStorageBookingCommandFromResourceAssembler;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform.StorageBookingResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/storage-bookings", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Storage Bookings", description = "Storage Bookings endpoints")
public class StorageBookingsController {
    private final StorageBookingCommandService storageBookingCommandService;
    private final StorageBookingQueryService storageBookingQueryService;

    public StorageBookingsController(StorageBookingCommandService storageBookingCommandService,
                                     StorageBookingQueryService storageBookingQueryService) {
        this.storageBookingCommandService = storageBookingCommandService;
        this.storageBookingQueryService = storageBookingQueryService;
    }

    @PostMapping
    @Operation(summary = "Register an Storage Booking",
            description = "Stores the Storage Booking.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Inspection record created",
                    content = @Content(schema = @Schema(implementation = StorageBookingResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "Vehicle already inspected on that date")
    })
    public ResponseEntity<?> createStorageBooking(@RequestBody CreateStorageBookingResource resource) {
        var command = CreateStorageBookingCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = storageBookingCommandService.handle(command)
                .flatMap(id -> storageBookingQueryService.handle(new GetStorageBookingByIdQuery(id))
                        .<Result<StorageBooking, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("StorageBooking", id.toString()))));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, StorageBookingResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED);
    }
}
