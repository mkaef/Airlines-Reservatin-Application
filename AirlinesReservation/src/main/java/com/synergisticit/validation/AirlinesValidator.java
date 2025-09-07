package com.synergisticit.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.Airlines;

@Component
public class AirlinesValidator implements Validator{

	@Override
	public boolean supports(Class<?> clazz) {
		
		return Airlines.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		Airlines a = (Airlines) target;
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airlinesId", "airlinesId.empty","airlinesId should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airlinesName", "airlinesName.empty","airlinesName should not be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "airlinesCode", "airlinesCode.empty","airlinesCode should not be empty");
		if(a.getAirlinesName().length()<2) {
			errors.rejectValue("airlinesName", "airlinesName.minLength", "AirlinesName should not be less than 2 characters.");
		}
		
		if(a.getAirlinesName().length()>100) {
			errors.rejectValue("airlinesName", "airlinesName.maxLength", "AirlinesName should not be greater than 100 characters.");
		
	}
		if(a.getAirlinesFlights().isEmpty()) {
			System.out.println("a.getAirlinesFlights(): "+a.getAirlinesFlights());
			errors.rejectValue("airlinesFlights", "airlinesFlights.empty.value", "Select at least one airlines Flight.");
		}

	}
}
