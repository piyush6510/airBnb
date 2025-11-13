package com.codingshuttele.project.airBnbApp.dto;

import java.math.BigDecimal;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@Data
@Setter
@Getter
public class RoomDto {
      
	
    private Long id;
    private String type;
    private BigDecimal basePrice;
    private String[] photos; 
    private String[] amenities;   
    private Integer totalCount;   
    private Integer capacity;

   
   
}
