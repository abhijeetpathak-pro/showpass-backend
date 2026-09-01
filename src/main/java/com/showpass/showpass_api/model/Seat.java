package com.showpass.showpass_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "seats")
public class Seat {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String seatNumber; // e.g., "A1", "A2", "B1"
	private String seatType; // "SILVER", "GOLD", "RECLINER"
	private boolean isBooked;
	
	
@ManyToOne
@JoinColumn(name = "showtime_id", nullable = false)
private Showtime showtime;

public Seat() {}

public Seat(String seatNumber, String seatType, boolean isBooked, Showtime showtime ) {
	this.seatNumber = seatNumber;
	this.seatType = seatType;
	this.isBooked = isBooked;
	this.showtime = showtime;
}

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getSeatNumber() {
	return seatNumber;
}

public void setSeatNumber(String seatNumber) {
	this.seatNumber = seatNumber;
}

public String getSeatType() {
	return seatType;
}

public void setSeatType(String seatType) {
	this.seatType = seatType;
}

public boolean isBooked() {
	return isBooked;
}

public void setBooked(boolean isBooked) {
	this.isBooked = isBooked;
}

public Showtime getShowtime() {
	return showtime;
}

public void setShowtime(Showtime showtime) {
	this.showtime = showtime;
}
	
}
