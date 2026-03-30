package com.shuni.homework3.service.impl;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.VenueRequest;
import com.shuni.homework3.model.entity.Venue;
import com.shuni.homework3.repository.VenueRepository;
import com.shuni.homework3.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {
    private final VenueRepository venueRepository;

    @Override
    public List<Venue> getAllVenues(Integer page, Integer size) {
        return venueRepository.findAllVenue(page,size);
    }

    @Override
    public Venue getVenueById(Integer venueId) throws NotFoundExceptionHandler {
        Venue venue = venueRepository.findVenueById(venueId);
        if(venue == null){
            throw new NotFoundExceptionHandler("Venue with ID " + venueId + " not found");
        }
        return venue;
    }

    @Override
    public Venue createVenue(VenueRequest request) {
        return venueRepository.saveVenue(request);
    }

    @Override
    public Venue updateVenue(Integer venueId, VenueRequest request) {
        return venueRepository.updateVenueById(venueId, request);
    }

    @Override
    public Venue deleteVenue(Integer venueId) {
        return venueRepository.deleteVenueById(venueId);
    }
}
