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

import com.synergisticit.domain.Airport;
import com.synergisticit.service.AirportService;
import com.synergisticit.validation.AirlinesValidator;
import com.synergisticit.validation.AirportValidator;

import jakarta.validation.Valid;

@Controller
public class AirportController {
	@Autowired AirportService airportService;
	@Autowired AirportValidator airportValidator;
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addValidators(airportValidator);
	}
	
	@RequestMapping("/airportForm")
	public ModelAndView airportForm(Airport airport) {
		ModelAndView mav = new ModelAndView("airportForm");
		mav.addObject("airports", airportService.getAllAirport());
		return mav;
	}
	
	@RequestMapping("/saveAirport")
	public ModelAndView saveAirport(@Valid @ModelAttribute Airport airport,BindingResult br, Model model) {
		ModelAndView mav = new ModelAndView("airportForm");
		System.out.println(br.hasErrors());
		if(br.hasErrors()) {
			mav.addObject("airports", airportService.getAllAirport());
			mav.setViewName("airportForm");
		}else {
			airportService.saveAirport(airport);
			mav.addObject("airports", airportService.getAllAirport());
		}
		
		return mav;
	}
	
	@RequestMapping("/updateAirport")
	public String updateAirport(Airport airport, Model model) {
	airport  =	airportService.getAirportById(airport.getAirportId());
	model.addAttribute("airport", airport);
	model.addAttribute("airports", airportService.getAllAirport());
		return "airportForm";
	}
	
	@RequestMapping("/deleteAirport")
	public String deleteAirport(Airport airport, Model model) {
		airportService.deleteById(airport.getAirportId());
		
		return "redirect:airportForm";
	}
	

}
