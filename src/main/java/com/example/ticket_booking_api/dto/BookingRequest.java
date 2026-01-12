package com.example.ticket_booking_api.dto;
import lombok.Data;

@Data
public class BookingRequest {
    private Long eventId;
    private Long sectionId;
    private int qty;
}
