package com.coldchain.storage.platform.u202415088.storage.interfaces.rest;

import com.coldchain.storage.platform.u202415088.storage.application.queries.GetAllColdRoomsQuery;
import com.coldchain.storage.platform.u202415088.storage.application.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202415088.storage.interfaces.rest.transform.ColdRoomResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/cold-rooms", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Cold Rooms", description = "Cold rooms endpoints")
public class ColdRoomsController {
    private final ColdRoomQueryService coldRoomQueryService;

    public ColdRoomsController(ColdRoomQueryService coldRoomQueryService) {
        this.coldRoomQueryService= coldRoomQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all cold rooms", description = "Retrieves every stored cold room.")
    public ResponseEntity<List<ColdRoomResource>> getAllColdRoomTasks() {
        var tasks = coldRoomQueryService.handle(new GetAllColdRoomsQuery());
        return ResponseEntity.ok(tasks.stream()
                .map(ColdRoomResourceFromEntityAssembler::toResourceFromEntity).toList());
    }
}
