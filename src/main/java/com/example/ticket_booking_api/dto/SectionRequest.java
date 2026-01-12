package com.example.ticket_booking_api.dto;

import lombok.Data;

@Data
public class SectionRequest {
    private String name;
    private double price;
    private int capacity;
}
