package com.example.ticket_booking_api.dto;

import com.example.ticket_booking_api.model.Booking;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private Long bookingId;
    private Long eventId;
    private Long sectionId;
    private int qty;
    private LocalDateTime createdAt;
    private String message;

    public BookingResponse(Booking booking) {
        this.bookingId = booking.getId();
        this.eventId = booking.getEventId();
        this.sectionId = booking.getSectionId();
        this.qty = booking.getQty();
        this.createdAt = booking.getCreatedAt();
        this.message = "Booking successful";
    }
}
