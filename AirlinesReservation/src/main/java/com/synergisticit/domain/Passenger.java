package com.synergisticit.domain;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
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

public class Passenger {
	
	@Id
	private Long passengerId;
	
	@NotEmpty
	private String passengerFirstName;
	
	@NotEmpty
	private String passengerLastName;
	
	@Email
	@NotEmpty
	private String passengerEmail;
	
	@NotEmpty
	private String passengerPhoneNo;
	
	@Enumerated(EnumType.STRING)
	private Gender passengerGender;
	
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate passengerDOB;
	
	@Valid
	@Embedded
	private Address passengerAddress;

}
