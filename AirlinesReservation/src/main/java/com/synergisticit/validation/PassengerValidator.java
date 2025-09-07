package com.synergisticit.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.Passenger;

@Component
public class PassengerValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		
		return Passenger.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		Passenger p = (Passenger) target;
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "passengerId", "passengerId.empty","passengerId should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "passengerFirstName", "passengerFirstNameId.empty","passengerFirstNameId should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "passengerLastName", "passengerLastName.empty","passengerLastName should not be empty");
		
		
		if(p.getPassengerFirstName().length()<2) {
			errors.rejectValue("passengerFirstName", "passengerFirstName.minLength", "PassengerFirstName should not be less than 2 characters.");
		}
		
		if(p.getPassengerFirstName().length()>100) {
			errors.rejectValue("passengerFirstName", "passengerFirstName.maxLength", "PassengerFirstName should not be greater than 100 characters.");
		}	
			
		if(p.getPassengerLastName().length()<2) {
				errors.rejectValue("passengerLastName", "passengerLastName.minLength", "passengerLastName should not be less than 2 characters.");
		}
			
		if(p.getPassengerLastName().length()>100) {
				errors.rejectValue("passengerLastName", "passengerLastName.maxLength", "PassengerLastName should not be greater than 100 characters.");
		
	    }
		
		if(p.getPassengerEmail()==null) {
			errors.rejectValue("passengerEmail", "passengerEmail.value", "you did not select passenger email.");
		}
		
		if(p.getPassengerPhoneNo()==null) {
			errors.rejectValue("passengerPhoneNo", "passengerPhoneNo.value", "you did not select passenger  phoneNo.");
		}
		
		if(p.getPassengerDOB()== null) {
			errors.rejectValue("passengerDOB", "passengerDOB.value", "you did not select passengerDOB.");
		}
		
		if(p.getPassengerGender()==null) {
			errors.rejectValue("passengerGender", "passengerGender.null", "Select passenger gender.");
		}
		
		if(p.getPassengerAddress()==null) {
			errors.rejectValue("passengerAddress", "passengerAddress.value", "you did not select passenger address.");
		}
	}
}

	


