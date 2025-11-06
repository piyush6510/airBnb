package com.codingshuttele.project.airBnbApp.Service;

import com.codingshuttele.project.airBnbApp.DTO.HotelDto;
import com.codingshuttele.project.airBnbApp.Entity.Hotel;

public interface HotelService {
    
	Hotel createNewHotel(HotelDto hotelDto);
	
	Hotel getHotelById(Long id);
}
