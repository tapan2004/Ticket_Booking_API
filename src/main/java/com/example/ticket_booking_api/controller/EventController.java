package com.example.ticket_booking_api.controller;

import com.example.ticket_booking_api.dto.EventRequest;
import com.example.ticket_booking_api.model.Event;
import com.example.ticket_booking_api.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping("/create")
    public ResponseEntity<Event> createEvent(@RequestBody EventRequest request) {
        Event event=eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEvent(@PathVariable Long id) {
        Event event=eventService.getEvent(id);
        return ResponseEntity.ok(event);
    }
}
