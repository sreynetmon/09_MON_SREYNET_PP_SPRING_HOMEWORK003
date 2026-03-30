package com.shuni.homework3.service;

import com.shuni.homework3.exception.NotFoundExceptionHandler;
import com.shuni.homework3.model.dto.request.AttendeeRequest;
import com.shuni.homework3.model.entity.Attendee;
import jakarta.validation.constraints.Min;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendees(@Min(1) Integer page, @Min(1) Integer size);

    Attendee getAttendeeById(@Min(value = 1, message = "eventId must be greater than 0") Integer attendeeId) throws NotFoundExceptionHandler;

    Attendee createAttendee(AttendeeRequest request);

    Attendee updateAttendee(Integer attendeeId, AttendeeRequest request);

    Attendee deleteAttendee(Integer attendeeId);

}
