package com.showpass.showpass_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.showpass.showpass_api.model.Seat;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
	List<Seat> findByShowtimeId(Long showtimeIs);

}
