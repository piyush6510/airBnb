package com.codingshuttele.project.airBnbApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingshuttele.project.airBnbApp.entities.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {

}
