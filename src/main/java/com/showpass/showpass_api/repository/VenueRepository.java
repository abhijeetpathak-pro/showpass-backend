package com.showpass.showpass_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.showpass.showpass_api.model.Venue;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {
}