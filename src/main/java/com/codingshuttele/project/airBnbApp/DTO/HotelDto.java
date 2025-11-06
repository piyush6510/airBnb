package com.codingshuttele.project.airBnbApp.DTO;

import com.codingshuttele.project.airBnbApp.Entity.HotelContactInfo;

import lombok.Data;
@Data
public class HotelDto {
    
	    private Long id;	   
	    private String name;
	    private String city;	   
	    private String[] photos;	    
	    private String[] amenities;	
	    private HotelContactInfo contactInfo;
	    private Boolean active;
}
