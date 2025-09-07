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

import com.synergisticit.domain.Flight;
import com.synergisticit.service.FlightService;
import com.synergisticit.validation.FlightValidator;

import jakarta.validation.Valid;

@Controller
public class FlightController {
	@Autowired FlightService flightService;
	@Autowired FlightValidator flightValidator;
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addValidators(flightValidator);
	}
	
	@RequestMapping("/flightForm")
	public ModelAndView flightForm(Flight flight) {
		ModelAndView mav = new ModelAndView();
		mav.addObject("flights", flightService.getAllFlights());
		return mav;
	}
	@RequestMapping("/saveFlight")
	public ModelAndView saveFlight(@Valid @ModelAttribute Flight flight, BindingResult br, Model model) {
		ModelAndView mav = new ModelAndView("flightForm");
		System.out.println(br.hasErrors());
		if(br.hasErrors()) {
			mav.addObject("flights", flightService.getAllFlights());
			mav.setViewName("flightForm");
		}else {
			flightService.saveFlight(flight);
			mav.addObject("flights", flightService.getAllFlights());
		}
		
	
		
		
		return mav;
	}
	
	@RequestMapping("/updateFlight")
	public String updateFlight(Flight flight, Model model) {
	flight = flightService.getFlightById(flight.getFlightId());
	model.addAttribute("flight", flight);
	model.addAttribute("flights", flightService.getAllFlights());
	
	return "flightForm";
	}
	
	@RequestMapping("/deleteFlight")
	public String deleteFlight(Flight flight, Model model) {
		flightService.deleteById(flight.getFlightId());
		
		return"redirec:flightForm";
	}
	
	
	

}
