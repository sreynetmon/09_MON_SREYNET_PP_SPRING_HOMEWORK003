package com.shuni.homework3.service;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.VenueRequest;
import com.shuni.homework3.model.entity.Venue;
import jakarta.validation.constraints.Min;

import java.util.List;

public interface VenueService {
    List<Venue> getAllVenues(@Min(1) Integer page, @Min(1) Integer size);

    Venue getVenueById(@Min(value = 1, message = "eventId must be greater than 0") Integer venueId) throws NotFoundExceptionHandler;

    Venue createVenue(VenueRequest request);

    Venue updateVenue(Integer venueId, VenueRequest request);

    Venue deleteVenue(Integer venueId);
}