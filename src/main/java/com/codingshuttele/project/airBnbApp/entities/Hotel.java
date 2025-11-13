package com.codingshuttele.project.airBnbApp.entities;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Getter;
import lombok.Setter;

@Entity
	@Getter
	@Setter
	@Table(name = "hotel")
	public class Hotel {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String name;

	    private String city;

	    @Column(columnDefinition = "TEXT[]")
	    private String[] photos;

	    @Column(columnDefinition = "TEXT[]")
	    private String[] amenities;

	    @CreationTimestamp
	    private LocalDateTime createdAt;

	    @UpdateTimestamp
	    private LocalDateTime updatedAt;

	    @Embedded
	    private HotelContactInfo contactInfo;

	    @Column(nullable = false)
	    private Boolean active;

		@ManyToOne
	    private User owner;
		
		@OneToMany(mappedBy = "hotel")
		private List<Room> rooms;
}
