package  com.example.ticket_booking_api.controller;

import com.example.ticket_booking_api.dto.BookingRequest;
import com.example.ticket_booking_api.dto.BookingResponse;
import com.example.ticket_booking_api.dto.ErrorResponse;
import com.example.ticket_booking_api.model.Booking;
import com.example.ticket_booking_api.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @RequestMapping("/book")
    public ResponseEntity<?> bookingTicket(@RequestBody BookingRequest request) {
        try {
            Booking booking = bookingService.bookingTicket(
                    request.getEventId(),
                    request.getSectionId(),
                    request.getQty()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new BookingResponse(booking));
        } catch (IllegalStateException | IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("An unexpected error occurred: " + e.getMessage()));
        }
    }

    @GetMapping("bookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}