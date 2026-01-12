package com.example.ticket_booking_api.dto;

import com.example.ticket_booking_api.model.Section;
import lombok.Data;

import java.util.List;
@Data
public class EventRequest {
    private String name;
    private List<SectionRequest> sections;
}
