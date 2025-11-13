package com.codingshuttele.project.airBnbApp.service;

import java.util.List;

import com.codingshuttele.project.airBnbApp.dto.RoomDto;

public interface RoomService {
     
    RoomDto createNewRoom(Long hotelId,RoomDto roomDto);
    
    List<RoomDto> getAllRoomsInHotel(Long roomId);
	
    RoomDto getRoomById(Long id);
	
	void deleteRoomById(Long id);
}
