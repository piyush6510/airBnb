package com.codingshuttele.project.airBnbApp.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.codingshuttele.project.airBnbApp.dto.HotelDto;
import com.codingshuttele.project.airBnbApp.entities.Hotel;
import com.codingshuttele.project.airBnbApp.entities.Room;
import com.codingshuttele.project.airBnbApp.exception.ResourceNotFoundException;
import com.codingshuttele.project.airBnbApp.repository.HotelRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService  {
	
	private final HotelRepository hotelRepository ;
	private final ModelMapper modelMapper;
	private final InventoryService inventoryService;
	@Override
	public HotelDto createNewHotel(HotelDto hotelDto) {
		log.info("Creting a new hotel with name :{}", hotelDto.getName());
		Hotel hotel=modelMapper.map(hotelDto,Hotel.class);
		hotel.setActive(false);
		hotel=hotelRepository.save(hotel);
		log.info("Creting a new hotel with Id :{}", hotelDto.getId());
        return modelMapper.map(hotel,HotelDto.class);
	}

	@Override
	public HotelDto getHotelById(Long id) {
		log.info("Getting a new hotel with Id :{}",id);
		Hotel hotel=hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Hotel Not Found With Id "+id));
		return modelMapper.map(hotel,HotelDto.class);
	}

	@Override
	public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
		log.info("Updating a new hotel with Id :{}",id);
		Hotel hotel=hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Hotel Not Found With Id "+id));
		modelMapper.map(hotelDto, hotel);
		hotel.setId(id);
		hotel=hotelRepository.save(hotel);
		return modelMapper.map(hotel, HotelDto.class);		
	}

	@Override
	@Transactional
	public void deleteHotelById(Long id) {
		Hotel hotel=hotelRepository
				.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Hotel Not Found With Id "+id));
		hotelRepository.deleteById(id);
		for(Room room:hotel.getRooms())
		{
			inventoryService.deleteFutureInventories(room);
		}
	}

	@Override
	@Transactional
	public void activateHotelById(Long id) {
		log.info("Activate Hotel  with Id :{}",id);
		Hotel hotel=hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Hotel Not Found With Id "+id));
		hotel.setActive(true);
		hotelRepository.save(hotel);
		//assuming do it once
		for(Room room:hotel.getRooms())
		{
			inventoryService.initializeRoomForAYear(room);
		}
	}
	
     
}
