package com.shuni.homework3.repository;

import com.shuni.homework3.model.dto.request.AttendeeRequest;
import com.shuni.homework3.model.entity.Attendee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AttendeeRepository {
    @Results(id = "attendeeMapper", value = {
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })

    @Select("SELECT * FROM attendees LIMIT #{size} OFFSET (#{page}-1)*#{size}")
    List<Attendee> findAllAttendee(Integer page, Integer size);

    @ResultMap("attendeeMapper")
    @Select("""
            SELECT * FROM attendees
            WHERE attendee_id = #{attendeeId}
            """)
    Attendee findAttendeeById(Integer attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
           INSERT INTO attendees (attendee_name, email)
           VALUES (#{req.attendeeName}, #{req.email})
           RETURNING *;
           """)
    Attendee saveAttendee(@Param("req") AttendeeRequest request);

    @ResultMap("attendeeMapper")
    @Select("""
            UPDATE attendees
            SET attendee_name = #{req.attendeeName}, email = #{req.email}
            WHERE attendee_id = #{req.attendeeId}
            RETURNING *;
            """)
    Attendee updateAttendeeById(Integer attendeeId,@Param("req") AttendeeRequest request);

    @ResultMap("attendeeMapper")
    @Select("""
            DELETE FROM attendees
            WHERE attendee_id = #{attendeeId}
            """)
    Attendee deleteAttendeeById(Integer attendeeId);
}
