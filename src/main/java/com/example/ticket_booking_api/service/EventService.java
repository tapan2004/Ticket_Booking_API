package com.example.ticket_booking_api.service;

import com.example.ticket_booking_api.dto.EventRequest;
import com.example.ticket_booking_api.model.Event;
import com.example.ticket_booking_api.model.Section;
import com.example.ticket_booking_api.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    public Event createEvent(EventRequest request) {
        Event event = new Event();
        event.setName(request.getName());

        if (request.getSections() != null && !request.getSections().isEmpty()) {
            List<Section> sections = request.getSections().stream().map(sr -> {
                Section s = new Section();
                s.setName(sr.getName());
                s.setPrice(sr.getPrice());
                s.setCapacity(sr.getCapacity());
                s.setRemaining(sr.getCapacity());
                s.setEvent(event);
                return s;
            }).toList();

            event.setSections(sections);
        }
        return eventRepository.save(event);
    }

    public Event getEvent(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Event not found with id: " + id));
    }
}
