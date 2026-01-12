package com.example.ticket_booking_api.service;

import com.example.ticket_booking_api.model.Booking;
import com.example.ticket_booking_api.model.Section;
import com.example.ticket_booking_api.repository.BookingRepository;
import com.example.ticket_booking_api.repository.SectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    private SectionRepository sectionRepository;
    @Autowired
    private BookingRepository bookingRepository;

    @Transactional
    public Booking bookingTicket(Long eventId, Long sectionId, int qty) {

        if (qty <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        // Fetch with Lock (Waits if another user is booking)
        Section section = sectionRepository
                .findByIdWithLock(sectionId, eventId)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Section " + sectionId + " does not belong to Event " + eventId
                        )
                );

        if (section.getRemaining() < qty) { // Check Availability
            throw new IllegalStateException(
                    "Only " + section.getRemaining() + " seats left");
        }

        section.setRemaining(section.getRemaining() - qty); // deduct Seats
        sectionRepository.save(section);

        // 4. Create and Save Booking
        Booking booking = new Booking(eventId, sectionId, qty);
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}
