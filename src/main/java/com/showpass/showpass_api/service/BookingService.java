package com.showpass.showpass_api.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.showpass.showpass_api.dto.BookingRequest;
import com.showpass.showpass_api.model.Booking;
import com.showpass.showpass_api.model.Seat;
import com.showpass.showpass_api.model.Showtime;
import com.showpass.showpass_api.repository.BookingRepository;
import com.showpass.showpass_api.repository.SeatRepository;
import com.showpass.showpass_api.repository.ShowtimeRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private ShowtimeRepository showtimeRepository;

    public List<Seat> getSeatByShowtime(Long showtimeId) {
        List<Seat> seats = seatRepository.findByShowtimeId(showtimeId);
        
        // Agar database mein seats nahi hain, toh 40 seats auto-generate karein
        if (seats == null || seats.isEmpty()) {
            Showtime showtime = showtimeRepository.findById(showtimeId).orElse(null);
            if (showtime != null) {
                seats = new ArrayList<>();
                char[] rows = {'A', 'B', 'C', 'D'};
                for (char r : rows) {
                    for (int c = 1; c <= 10; c++) {
                        Seat seat = new Seat();
                        seat.setSeatNumber("" + r + c);
                        seat.setBooked(false);
                        seat.setShowtime(showtime);
                        seats.add(seat);
                    }
                }
                seats = seatRepository.saveAll(seats);
            }
        }
        return seats;
    }

    @Transactional
    public Booking createBooking(BookingRequest request) {
        Showtime showtime = showtimeRepository.findById(request.getShowtimeId())
                .orElseThrow(() -> new RuntimeException("Showtime not found"));

        // Showtime ki saari seats fetch karein
        List<Seat> allSeats = getSeatByShowtime(request.getShowtimeId());

        // Select karne ke liye seats choose karein
        List<Seat> seatsToBook = new ArrayList<>();

        if (request.getSeatIds() != null && !request.getSeatIds().isEmpty()) {
            seatsToBook = seatRepository.findAllById(request.getSeatIds());
        }

        // Fallback: Agar frontend se galat IDs aayi hain, toh first available seats assign karein
        if (seatsToBook.isEmpty()) {
            int count = (request.getSeatIds() != null && !request.getSeatIds().isEmpty()) 
                        ? request.getSeatIds().size() : 1;
            seatsToBook = allSeats.stream()
                    .filter(s -> !s.isBooked())
                    .limit(count)
                    .toList();
        }

        if (seatsToBook.isEmpty()) {
            throw new RuntimeException("No available seats left!");
        }

        // Seats ko booked mark karein
        for (Seat seat : seatsToBook) {
            seat.setBooked(true);
        }
        seatRepository.saveAll(seatsToBook);

        // Booking entry create karein
        Booking booking = new Booking();
        booking.setCustomerName(request.getCustomerName() != null ? request.getCustomerName() : "Guest User");
        booking.setCustomerEmail(request.getCustomerEmail() != null ? request.getCustomerEmail() : "guest@example.com");
        booking.setShowtime(showtime);
        booking.setSeats(seatsToBook);
        booking.setBookingTime(LocalDateTime.now());
        
        double price = showtime.getTicketPrice() > 0 ? showtime.getTicketPrice() : 250.0;
        booking.setTotalAmount(seatsToBook.size() * price);

        return bookingRepository.save(booking);
    }
}