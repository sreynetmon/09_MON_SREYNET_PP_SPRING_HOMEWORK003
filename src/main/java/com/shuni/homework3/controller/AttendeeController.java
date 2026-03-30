package com.shuni.homework3.controller;


import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.AttendeeRequest;
import com.shuni.homework3.model.dto.response.ApiResponse;
import com.shuni.homework3.model.entity.Attendee;
import com.shuni.homework3.service.AttendeeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
public class AttendeeController {
    private final AttendeeService attendeeService;

    @GetMapping
    @Operation(summary = "Get all attendees")
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendees(
            @RequestParam(defaultValue = "1") @Min(1) Integer page,
            @RequestParam(defaultValue = "10") @Min(1) Integer size) {
        return ResponseEntity.ok(ApiResponse.<List<Attendee>>builder()
                .timestamp(Instant.now())
                .message("Retrieved attendees successfully")
                .status("OK")
                .payload(attendeeService.getAllAttendees(page, size))
                .build());
    }

    @GetMapping("/{attendeeId}")
    @Operation(summary = "Get attendee by ID")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@PathVariable @Min(value = 1, message = "attendeeId must be greater than 0") Integer attendeeId) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Retrieved attendee with id " + attendeeId +" successfully")
                .status("OK")
                .payload(attendeeService.getAttendeeById(attendeeId))
                .build());
    }

    @PostMapping
    @Operation(summary = "Create attendee")
    public ResponseEntity<ApiResponse<Attendee>> createAttendee(@RequestBody AttendeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Created attendee successfully")
                .status("Created")
                .payload(attendeeService.createAttendee(request))
                .build());
    }

    @PutMapping("/{attendeeId}")
    @Operation(summary = "Update attendee by ID")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendee(@PathVariable Integer attendeeId,  @RequestBody AttendeeRequest request) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Attendee>builder()
                .timestamp(Instant.now())
                .message("Updated attendee with id " + attendeeId+" successfully")
                .status("OK")
                .payload(attendeeService.updateAttendee(attendeeId, request))
                .build());
    }

    @DeleteMapping("/{attendeeId}")
    @Operation(summary = "Delete attendee by ID")
    public ResponseEntity<ApiResponse<Void>> deleteAttendee(@PathVariable Integer attendeeId) throws NotFoundExceptionHandler {
        attendeeService.deleteAttendee(attendeeId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(Instant.now())
                .message("Deleted attendee with id " + attendeeId+" successfully")
                .status("OK")
                .build());
    }
}
