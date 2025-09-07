package com.synergisticit.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.Airport;

@Component
public class AirportValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		
		return Airport.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		Airport ap = (Airport) target;
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airportId", "airportId.empty", "airportId should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airportCode", "airportCode.empty", "airportCode should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airportName", "airportName.empty", "airportName should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airportCity", "airportCity", "airportCity should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airportId", "airportId.empty", "airportId should not be empty");
		if(ap.getAirportName().length()<2) {
			errors.rejectValue("airportName", "airportName.minLength", "AirportName should not be less than 2 characters.");
		}
		
		if(ap.getAirportName().length()>100) {
			errors.rejectValue("airportName", "airportName.maxLength", "AirportName should not be greater than 100 characters.");
		
	}
		if(ap.getAirportArrivalFlights().isEmpty()) {
			System.out.println("ap.getAirportArrivalFlights(): "+ap.getAirportArrivalFlights());
			errors.rejectValue("airportArrivalFlights", "airportArrivalFlights.empty.value", "Select at least one airportArrival Flight.");
		}
		
		if(ap.getAirportDepartureFlights().isEmpty()) {
			System.out.println("ap.getAirportDepartureFlights(): "+ap.getAirportDepartureFlights());
			errors.rejectValue("airportDepartureFlights", "irportDepartureFlights.empty.value", "Select at least one airportDeparture Flight.");
		}
		
	}

}
