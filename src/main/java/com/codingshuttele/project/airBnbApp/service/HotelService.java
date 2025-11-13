package com.codingshuttele.project.airBnbApp.service;

import com.codingshuttele.project.airBnbApp.dto.HotelDto;

public interface HotelService {
    
	HotelDto createNewHotel(HotelDto hotelDto);
	
	HotelDto getHotelById(Long id);
	
	HotelDto updateHotelById(Long id,HotelDto hotelDto);
	
	void deleteHotelById(Long id);
	
	void activateHotelById(Long id);
}
