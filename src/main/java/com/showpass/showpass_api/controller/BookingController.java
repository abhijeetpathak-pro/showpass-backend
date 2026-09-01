package com.showpass.showpass_api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.showpass.showpass_api.dto.BookingRequest;
import com.showpass.showpass_api.model.Booking;
import com.showpass.showpass_api.model.Seat;
import com.showpass.showpass_api.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/seats/{showtimeId}")
    public List<Seat> getSeats(@PathVariable Long showtimeId) {
        return bookingService.getSeatByShowtime(showtimeId);
    }

    @PostMapping
    public Booking bookTickets(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request);
    }
}