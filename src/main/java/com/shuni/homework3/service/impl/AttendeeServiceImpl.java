package com.shuni.homework3.service.impl;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.AttendeeRequest;
import com.shuni.homework3.model.entity.Attendee;
import com.shuni.homework3.model.entity.Venue;
import com.shuni.homework3.repository.AttendeeRepository;
import com.shuni.homework3.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepository;
    @Override
    public List<Attendee> getAllAttendees(Integer page, Integer size) {
        return attendeeRepository.findAllAttendee(page,size);
    }

    @Override
    public Attendee getAttendeeById(Integer attendeeId) throws NotFoundExceptionHandler {
        Attendee attendee = attendeeRepository.findAttendeeById(attendeeId);
        if(attendee == null){
            throw new NotFoundExceptionHandler("Attendee with ID " + attendeeId + " not found");
        }
        return attendee;
    }

    @Override
    public Attendee createAttendee(AttendeeRequest request) {
        return attendeeRepository.saveAttendee(request);
    }

    @Override
    public Attendee updateAttendee(Integer attendeeId, AttendeeRequest request) {
        return attendeeRepository.updateAttendeeById(attendeeId, request);
    }

    @Override
    public Attendee deleteAttendee(Integer attendeeId) {
        return attendeeRepository.deleteAttendeeById(attendeeId);
    }
}
