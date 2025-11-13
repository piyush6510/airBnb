package com.codingshuttele.project.airBnbApp.service;

import com.codingshuttele.project.airBnbApp.entities.Room;

public interface InventoryService {

	void initializeRoomForAYear(Room room);
	
	void deleteFutureInventories(Room Room);
}
