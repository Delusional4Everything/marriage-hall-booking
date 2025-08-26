package com.wipro.marriagehallbooking.controller;


import com.wipro.marriagehallbooking.entity.Booking;
import com.wipro.marriagehallbooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Map<String, Object> request) {
        Long userId = ((Number) request.get("userId")).longValue();
        Long hallId = ((Number) request.get("hallId")).longValue();

        LocalDate date = LocalDate.parse((String) request.get("date"));
        String status = (String) request.get("status");

        Booking booking = new Booking();
        booking.setDate(date);
        booking.setStatus(status);

        Booking savedBooking = bookingService.createBooking(userId, hallId, booking);
        return ResponseEntity.ok(savedBooking);
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}
