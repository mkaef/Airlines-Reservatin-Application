package com.synergisticit.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
	
	@Id
	private Long reservationNumber; //ticket number
	
	@ManyToOne
	//@NotEmpty(message = "Please provide passenger info")
	private Passenger passenger;
	
	@ManyToOne
	//@NotEmpty(message = "Please provide flight info")
	private Flight flight;
	
	private int checkedBags;
	
	//@NotEmpty(message = "Please provide chechedIn status")
	private boolean checkedIn;

}
