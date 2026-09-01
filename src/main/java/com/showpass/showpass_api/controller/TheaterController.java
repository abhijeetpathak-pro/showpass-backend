package com.showpass.showpass_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.showpass.showpass_api.model.Theater;
import com.showpass.showpass_api.service.TheaterService;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

	@Autowired
	private TheaterService theaterService;
	
	@PostMapping
	public Theater addTheater(@RequestBody Theater theater) {
		return theaterService.addTheater(theater);
	}
	
	@GetMapping
	public List<Theater> getAllTheaters(){
		return theaterService.getAllTheaters();
	}
	
}
