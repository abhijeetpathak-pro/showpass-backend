package com.showpass.showpass_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.showpass.showpass_api.model.Showtime;

@Repository
public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {

	List<Showtime> findByShowItemId(Long showItemId);
}
