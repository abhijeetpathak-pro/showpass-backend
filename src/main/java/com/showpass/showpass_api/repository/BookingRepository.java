package com.showpass.showpass_api.repository;

import org.springframework.stereotype.Repository;

import com.showpass.showpass_api.model.Booking;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
	

}
