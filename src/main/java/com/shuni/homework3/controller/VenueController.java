package com.shuni.homework3.controller;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.VenueRequest;
import com.shuni.homework3.model.dto.response.ApiResponse;
import com.shuni.homework3.model.entity.Venue;
import com.shuni.homework3.service.VenueService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;


@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {
    private final VenueService venueService;

    @GetMapping
    @Operation(summary = "Get all venues")
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenues(
            @RequestParam(defaultValue = "1") @Min(1) Integer page,
            @RequestParam(defaultValue = "10") @Min(1) Integer size
    ){
        return ResponseEntity.ok(ApiResponse.<List<Venue>>builder()
                .timestamp(Instant.now())
                .message("Retrieved venues successfully")
                .status("OK")
                .payload(venueService.getAllVenues(page, size))
                .build()
        );
    }

    @GetMapping("/{venueId}")
    @Operation(summary = "Get venue by ID")
    public ResponseEntity<ApiResponse<Venue>> getVenueById(
            @PathVariable @Min(value = 1, message = "venueId must be greater than 0") Integer venueId
    ) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Retrieved venues by ID " + venueId +" successfully")
                .status("OK")
                .payload(venueService.getVenueById(venueId))
                .build()
        );
    }

    @PostMapping
    @Operation(summary = "Create venue")
    public ResponseEntity<ApiResponse<Venue>> createVenue( @RequestBody VenueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Created venue successfully")
                .status("Created")
                .payload(venueService.createVenue(request))
                .build());
    }

    @PutMapping("/{venueId}")
    @Operation(summary = "Update venue bby ID")
    public ResponseEntity<ApiResponse<Venue>> updateVenue(@PathVariable Integer venueId, @RequestBody VenueRequest request) throws NotFoundExceptionHandler {
        return ResponseEntity.ok(ApiResponse.<Venue>builder()
                .timestamp(Instant.now())
                .message("Update venue with id " + venueId + " successfully")
                .status("OK")
                .payload(venueService.updateVenue(venueId, request))
                .build());
    }

    @DeleteMapping("/{venueId}")
    @Operation(summary = "Delete venue by ID")
    public ResponseEntity<ApiResponse<Void>> deleteVenue(@PathVariable Integer venueId) throws NotFoundExceptionHandler {
        venueService.deleteVenue(venueId);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(Instant.now())
                .message("Deleted venue id "+ venueId +" successfully")
                .status("OK")
                .build());
    }
}
