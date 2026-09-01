package com.showpass.showpass_api.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.showpass.showpass_api.model.ShowItem;

@Repository
public interface ShowItemRepository extends JpaRepository<ShowItem, Integer> {
	
}
