package com.example.ticket_booking_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String error;
    private String message;

    public ErrorResponse(String message) {
        this.error = "BOOKING_FAILED";
        this.message = message;
    }
}
