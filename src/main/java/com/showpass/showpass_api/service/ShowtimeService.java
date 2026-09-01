package com.showpass.showpass_api.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.showpass.showpass_api.model.Seat;
import com.showpass.showpass_api.model.Showtime;
import com.showpass.showpass_api.repository.SeatRepository;
import com.showpass.showpass_api.repository.ShowtimeRepository;

@Service
public class ShowtimeService {

    @Autowired
    private ShowtimeRepository showtimeRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Transactional
    public Showtime addShowtime(Showtime showtime) {
        // 1. Showtime save hoga
        Showtime savedShowtime = showtimeRepository.save(showtime);

        // 2. Us showtime ke liye automatically 40 seats (A1 to D10) create hongi
        List<Seat> seats = new ArrayList<>();
        char[] rows = {'A', 'B', 'C', 'D'};

        for (char r : rows) {
            for (int c = 1; c <= 10; c++) {
                Seat seat = new Seat();
                seat.setSeatNumber("" + r + c);
                seat.setBooked(false);
                seat.setShowtime(savedShowtime);
                seats.add(seat);
            }
        }
        seatRepository.saveAll(seats);

        return savedShowtime;
    }

    public List<Showtime> getShowtimeBYMovie(Long showItemId) {
        return showtimeRepository.findByShowItemId(showItemId);
    }
}