package com.codingshuttele.project.airBnbApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingshuttele.project.airBnbApp.Entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {

}
