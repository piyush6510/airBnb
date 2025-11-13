package com.codingshuttele.project.airBnbApp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codingshuttele.project.airBnbApp.dto.RoomDto;
import com.codingshuttele.project.airBnbApp.entities.Hotel;
import com.codingshuttele.project.airBnbApp.entities.Room;
import com.codingshuttele.project.airBnbApp.exception.ResourceNotFoundException;
import com.codingshuttele.project.airBnbApp.repository.HotelRepository;
import com.codingshuttele.project.airBnbApp.repository.InventoryRepository;
import com.codingshuttele.project.airBnbApp.repository.RoomRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{

    private final InventoryRepository inventoryRepository;
     private final HotelRepository hotelRepository;
	 private final RoomRepository roomRepository;
	 private final ModelMapper modelMapper;
	 private final InventoryService inventoryService;

    
	@Override
	public RoomDto createNewRoom(Long hotelId,RoomDto roomDto) {
		log.info("Creting a new room with name :{}"+hotelId);
		Hotel hotel=hotelRepository
				.findById(hotelId)
				.orElseThrow(
						()->new ResourceNotFoundException("Hotel Not Found With Id:"+hotelId)
				);
		Room room =modelMapper.map(roomDto,Room.class);
		room.setHotel(hotel);
		room=roomRepository.save(room);
     
		 if(hotel.getActive())
		 {
			 inventoryService.initializeRoomForAYear(room);
		 }
	     return modelMapper.map(room, RoomDto.class);
	}

	@Override
	public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
		log.info("Getting All room with name :{}",hotelId);
		Hotel hotel=hotelRepository
				.findById(hotelId)
				.orElseThrow(
						()->new ResourceNotFoundException("Hotel Not Found With Id:"+hotelId)
				);
		  return hotel.getRooms()
				  .stream()
				  .map((element)->modelMapper.map(element,RoomDto.class))
				  .collect(Collectors.toList());
	}

	

	@Override
	@Transactional
	public void deleteRoomById(Long roomId) {
		log.info("deleting  the  room By ID :{}",roomId);
		Room room=roomRepository
				.findById(roomId)
				.orElseThrow(()->new ResourceNotFoundException("Hotel Not Found With Id "+roomId));
		 inventoryService.deleteFutureInventories(room); 
		 roomRepository.deleteById(roomId);
	     
	}

	@Override
	public RoomDto getRoomById(Long roomId) {
		log.info("Getting the  room By ID :{}",roomId);
		Room room=roomRepository
				.findById(roomId)
				.orElseThrow(
						()->new ResourceNotFoundException("room Not Found With Id:"+roomId)
				);
		return modelMapper.map(room,RoomDto.class);
	}

}
