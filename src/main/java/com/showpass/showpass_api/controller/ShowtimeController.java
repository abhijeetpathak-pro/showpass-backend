package com.showpass.showpass_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.showpass.showpass_api.model.Showtime;
import com.showpass.showpass_api.service.ShowtimeService;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {
    
    @Autowired
    private ShowtimeService showtimeService;
    
    @PostMapping
    public Showtime addShowtime(@RequestBody Showtime showtime) {
        return showtimeService.addShowtime(showtime);
    }
    
    @GetMapping("/movie/{movieId}")
    public List<Showtime> getShowtimeByMovie(@PathVariable Long movieId) {
        return showtimeService.getShowtimeBYMovie(movieId);
    }
}