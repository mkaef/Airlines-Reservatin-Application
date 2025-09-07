package com.synergisticit.validation;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.Flight;

@Component
public class FlightValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		
		return Flight.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		Flight f = (Flight) target;
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightId", "flightId.empty","flightId should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightNumber", "flightNumber.empty","flightNumber should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightAirline", "flightAirline.empty","flightAirline should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightDepartureCity", "flightDepartureCity.empty","flightDepartureCity should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightArrivalCity", "flightArrivalCity.empty","flightArrivalCity should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightCapacity", "flightCapacity.empty","flightCapacity should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightPric", "flightPric.empty","flightPric should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flightSeatsBooked", "flightSeatsBooked.empty","flightSeatsBooked should not be empty");
		if (f.getFlightDepartureDate()== null) {
			errors.rejectValue("flightDepartureDate", "flightDepartureDate.value", "You did not select flightDepartureDate.");
		}
		
		if (f.getFlightDepartureTime()== null) {
			errors.rejectValue("flightDepartureTime", "flightDepartureTime.value", "You did not select flightDepartureTime.");
		}
		
		if (f.getFlightArrivalDate()== null) {
			errors.rejectValue("flightArrivalDate", "flightArrivalDate.value", "You did not select flightArrivalDate.");
			
		}
		if (f.getFlightArrivalTime()== null) {
			errors.rejectValue("flightArrivalTime", "flightArrivalTime.value", "You did not select flightArrivalTime.");
		}
	}

}
