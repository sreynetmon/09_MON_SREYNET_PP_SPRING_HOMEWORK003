package com.shuni.homework3.repository;
import com.shuni.homework3.model.dto.request.VenueRequest;
import com.shuni.homework3.model.entity.Venue;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface VenueRepository {
    @Results(id = "venueMapper", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })

    @Select("SELECT * FROM venues LIMIT #{size} OFFSET (#{page} -1) * #{size}")
    List<Venue> findAllVenue(Integer page, Integer size);

    @ResultMap("venueMapper")
    @Select("""
            SELECT * FROM venues
            WHERE venue_id = #{venueId}
            """)
    Venue findVenueById(Integer venueId);

    @ResultMap("venueMapper")
    @Select("""
            INSERT INTO venues (venue_name, location)
            VALUES (#{req.venueName}, #{req.location})
            RETURNING *;
            """)
    Venue saveVenue(@Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
            UPDATE venues
            SET venue_name = #{req.venueName}, location = #{req.location}
            WHERE venue_id = #{req.venueId}
            RETURNING *;
            """)
    Venue updateVenueById(Integer venueId, @Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
            DELETE FROM venues
            WHERE venue_id = #{venueId}
            RETURNING *;
            """)
    Venue deleteVenueById(Integer venueId);
}
