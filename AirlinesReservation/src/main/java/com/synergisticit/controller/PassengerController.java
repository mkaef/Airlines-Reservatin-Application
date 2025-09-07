package com.synergisticit.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


import com.synergisticit.domain.Passenger;
import com.synergisticit.service.PassengerService;
import com.synergisticit.validation.PassengerValidator;

import jakarta.validation.Valid;

@Controller
public class PassengerController {
	@Autowired PassengerService passengerService;
	
	@Autowired PassengerValidator passengerValidator;
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addValidators(passengerValidator);
	}
	
	@RequestMapping("/passengerForm")
	public ModelAndView passengerForm(Passenger passenger, Model model) {
		System.out.println("Eric");
		ModelAndView mav = new ModelAndView("passengerForm");
		mav.addObject("passengers", passengerService.findAllPassengers());
		return mav;
	}
	
	@RequestMapping("/savePassenger")
	public ModelAndView savePassenger(@Valid @ModelAttribute Passenger passenger, BindingResult br, Model model) {
		ModelAndView mav = new ModelAndView("passengerForm");
		System.out.println("br.hasErrors():"+br.hasErrors());
		if(br.hasErrors()) {
			mav.addObject("passengers", passengerService.findAllPassengers());
			mav.setViewName("passengerForm");
			return mav;
		}else {
			passengerService.save(passenger);
			mav.addObject("passengers", passengerService.findAllPassengers());
		
			return mav;
		}
		
	}
	@RequestMapping("/updatePassenger")
	public String updatePassenger(Passenger passenger, Model model) {
	
	Passenger p  = passengerService.findById(passenger.getPassengerId());
	model.addAttribute("p", p);
	model.addAttribute("selectedGender",p.getPassengerGender());
	model.addAttribute("passenger", passenger);
	model.addAttribute("passengers", passengerService.findAllPassengers());
		return "passengerForm";
	}
	@RequestMapping("/deletePassenger")
	public String deletePassenger(Passenger passenger, Model model) {
		passengerService.deleteById(passenger.getPassengerId());
		
		return "redirect:passengerForm";
	}
	
}
