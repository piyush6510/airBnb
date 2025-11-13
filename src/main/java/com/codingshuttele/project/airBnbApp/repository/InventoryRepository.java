package com.codingshuttele.project.airBnbApp.repository;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingshuttele.project.airBnbApp.entities.Inventory;
import com.codingshuttele.project.airBnbApp.entities.Room;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
   
	void deleteByDateAfterAndRoom(LocalDate date,Room room);
}
