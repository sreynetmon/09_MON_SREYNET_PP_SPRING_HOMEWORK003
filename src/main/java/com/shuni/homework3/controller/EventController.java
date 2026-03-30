package com.shuni.homework3.controller;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.EventRequest;
import com.shuni.homework3.model.dto.response.ApiResponse;
import com.shuni.homework3.model.entity.Event;
import com.shuni.homework3.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @GetMapping
    @Operation(summary = "Get all events")
    public ResponseEntity<ApiResponse<List<Event>>> getAllEvents(
            @RequestParam(defaultValue = "1") @Min(1) Integer page,
            @RequestParam(defaultValue = "10") @Min(1) Integer size
    ) {
        return ResponseEntity.ok(ApiResponse.<List<Event>>builder()
                .timestamp(Instant.now())
                .message("Retrieved events successfully")
                .status("OK")
                .payload(eventService.getAllEvents(page, size))
                .build());
    }

    @GetMapping("/{eventId}")
    @Operation(summary = "Get event by ID")
    public ResponseEntity<ApiResponse<Event>> getEventById(
            @PathVariable @Min(value = 1, message = "eventId must be greater than 0") Integer eventId
    ) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Retrieved event by ID " + eventId +" successfully")
                .status("OK")
                .payload(eventService.getEventById(eventId))
                .build());
    }

    @PostMapping
    @Operation(summary = "Create new event")
    public ResponseEntity<ApiResponse<Event>> createEvent( @RequestBody EventRequest request) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Created event successfully")
                .status("OK")
                .payload(eventService.createEvent(request))
                .build());
    }

    @PutMapping("/{eventId}")
    @Operation(summary = "Update event by ID")
    public ResponseEntity<ApiResponse<Event>> updateEvent(
            @PathVariable Integer eventId,
            @RequestBody EventRequest request
    ) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Updated event with id" + eventId+" successfully")
                .status("OK")
                .payload(eventService.updateEvent(eventId, request))
                .build());
    }

    @DeleteMapping("/{eventId}")
    @Operation(summary = "Delete event by ID")
    public ResponseEntity<ApiResponse<Event>> deleteEvent(
            @PathVariable Integer eventId
    ) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Event>builder()
                .timestamp(Instant.now())
                .message("Deleted event with id" + eventId+" successfully")
                .status("OK")
                .payload(eventService.deleteEvent(eventId))
                .build());
    }
}
