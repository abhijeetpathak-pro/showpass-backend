package com.showpass.showpass_api.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "showtimes")
public class Showtime {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "show_item_id")
	private ShowItem showItem;
	
	@ManyToOne
	@JoinColumn(name = "theater_id")
	private Theater theater;
	
	private LocalDateTime startTime;
	private double ticketPrice;
	private int screenNumber;
	
	public Showtime() {}
	
	public Showtime(ShowItem showItem, Theater theater, LocalDateTime startTime, double ticketPrice, int screenNumber) {
		this.showItem = showItem;
		this.theater = theater;
		this.startTime = startTime;
		this.ticketPrice = ticketPrice;
		this.screenNumber = screenNumber;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ShowItem getShowItem() {
		return showItem;
	}

	public void setShowItem(ShowItem showItem) {
		this.showItem = showItem;
	}

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public double getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public int getScreenNumber() {
		return screenNumber;
	}

	public void setScreenNumber(int screenNumber) {
		this.screenNumber = screenNumber;
	}
}