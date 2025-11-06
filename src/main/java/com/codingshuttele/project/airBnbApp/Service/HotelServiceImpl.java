package com.codingshuttele.project.airBnbApp.Service;

import org.springframework.stereotype.Service;

import com.codingshuttele.project.airBnbApp.DTO.HotelDto;
import com.codingshuttele.project.airBnbApp.Entity.Hotel;
import com.codingshuttele.project.airBnbApp.Repository.HotelRepository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
@RequiredArgsConstructor

public class HotelServiceImpl implements HotelService  {

	private final HotelRepository hotelRepository ;
	public HotelServiceImpl(HotelRepository hotelRepository) {
		this.hotelRepository = hotelRepository;
	}
	@Override
	public Hotel createNewHotel(HotelDto hotelDto) {
		
		return null;
	}

	@Override
	public Hotel getHotelById(Long id) {
		
		return null;
	}
     
}
