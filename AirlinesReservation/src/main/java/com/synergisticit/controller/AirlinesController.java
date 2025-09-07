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

import com.synergisticit.domain.Airlines;
import com.synergisticit.service.AirlinesService;
import com.synergisticit.validation.AirlinesValidator;

import jakarta.validation.Valid;

@Controller
public class AirlinesController {
	
	@Autowired AirlinesService airlinesService;
	@Autowired AirlinesValidator airlinesValidator;
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addValidators(airlinesValidator);
	}
	
	@RequestMapping("/airlinesForm")
	public ModelAndView airlinesForm(Airlines airlines) {
		ModelAndView mav = new ModelAndView("airlinesForm");
		mav.addObject("airlineses", airlinesService.getAllAirlines());
		return mav;
	}
	
	@RequestMapping("/saveAirlines")
	public ModelAndView saveAirlines(@Valid @ModelAttribute Airlines airlines, BindingResult br, Model model) {
		ModelAndView mav = new ModelAndView("airlinesForm");
		if(br.hasErrors()) {
			mav.addObject("airlines", airlinesService.getAllAirlines());
			mav.setViewName("airlinesForm");
		}else {
			airlinesService.saveAirlines(airlines);
			mav.addObject("airlineses", airlinesService.getAllAirlines());
		}
		return mav;
	}
	@RequestMapping("/updateAirlines")
	public String updateAirlines(Airlines airlines, Model model) {
	airlines  =	airlinesService.getAirlinesById(airlines.getAirlinesId());
	model.addAttribute("airlines", airlines);
	model.addAttribute("airlineses", airlinesService.getAllAirlines());
		return "airlinesForm";
	}
	@RequestMapping("/deleteAirlines")
	public String deleteAirlines(Airlines airlines, Model mopdel) {
		airlinesService.deleteById(airlines.getAirlinesId());
		
		return "redirect:airlinesForm";
	}
	
	
		
}
