package com.synergisticit.validation;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.Reservation;

public class ReservationValidation implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		
		return Reservation.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		Reservation re = (Reservation) target;
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "passenger", "passenger.empty","Please provide passenger information");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "flight", "flight.empty","Please provide flight information");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "checkedBags", "checkedBags.empty","Please check Bags");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "checkedIn", "checkedIn.empty","Please checkIn");
		
	}

}

