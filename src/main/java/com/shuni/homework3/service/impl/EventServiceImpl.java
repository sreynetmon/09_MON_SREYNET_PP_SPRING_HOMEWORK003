package com.shuni.homework3.service.impl;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.EventRequest;
import com.shuni.homework3.model.entity.Event;
import com.shuni.homework3.model.entity.Venue;
import com.shuni.homework3.repository.EventRepository;
import com.shuni.homework3.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    @Override
    public List<Event> getAllEvents(Integer page, Integer size) {
        return eventRepository.findAllEvents(page, size);
    }

    @Override
    public Event getEventById(Integer eventId) throws NotFoundExceptionHandler {
        Event event = eventRepository.findEventById(eventId);
        if(event == null){
            throw new NotFoundExceptionHandler("Venue with ID " + eventId + " not found");
        }
        return event;
    }

    @Override
    public Event createEvent(EventRequest request) {
        return eventRepository.saveEvent(request);
    }

    @Override
    public Event updateEvent(Integer eventId, EventRequest request) {
        return eventRepository.updateEventById(eventId,request);
    }

    @Override
    public Event deleteEvent(Integer eventId) {
        return eventRepository.deleteEventById(eventId);
    }
}
