package com.synergisticit.validation;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.synergisticit.domain.User;

@Component
public class UserValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		
		return User.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		User user = (User) target;
		
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "userId", "user.userId.null", "User Id must be present");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "username", "user.username.empty", "User Name should not  be empty");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "password", "user.password.empty", "User password is required");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "email", "user.email.empty", "User email is required");
		ValidationUtils.rejectIfEmptyOrWhitespace(errors, "mobileNo", "user.mobileNo.empty", "User mobileNo should not be empty");
		
	}

}
