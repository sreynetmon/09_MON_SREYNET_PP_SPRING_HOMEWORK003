package com.shuni.homework3.model.dto.request;

import com.shuni.homework3.model.entity.Venue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {
    @NotBlank(message = "Event name cannot be blank")
    private String eventName;
    @NotNull
    private Timestamp eventDate;
    @NotNull
    private Venue venueId;
}
