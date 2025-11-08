package com.codingshuttele.project.airBnbApp.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.codingshuttele.project.airBnbApp.dto.HotelDto;
import com.codingshuttele.project.airBnbApp.entities.Hotel;
import com.codingshuttele.project.airBnbApp.exception.ResourceNotFoundException;
import com.codingshuttele.project.airBnbApp.repository.HotelRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService  {
	
	private final HotelRepository hotelRepository ;
	private final ModelMapper modelMapper;
	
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
	public void deleteHotelById(Long id) {
		boolean exists=hotelRepository.existsById(id);
		if(!exists)throw new ResourceNotFoundException("Hotel Not found with Id"+id);
		hotelRepository.deleteById(id);
		//TODO: delete the future inventories for this hotel
	}
	
     
}
