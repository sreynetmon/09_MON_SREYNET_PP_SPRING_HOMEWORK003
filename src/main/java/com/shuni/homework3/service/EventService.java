package com.shuni.homework3.service;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.EventRequest;
import com.shuni.homework3.model.entity.Event;
import jakarta.validation.constraints.Min;

import java.util.List;

public interface EventService {
    List<Event> getAllEvents(@Min(1) Integer page, @Min(1) Integer size);

    Event getEventById(@Min(value = 1, message = "eventId must be greater than 0") Integer eventId) throws NotFoundExceptionHandler;

    Event createEvent(EventRequest request);

    Event updateEvent(Integer eventId, EventRequest request);

    Event deleteEvent(Integer eventId);
}
