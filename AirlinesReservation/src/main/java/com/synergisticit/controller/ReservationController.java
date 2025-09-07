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

import com.synergisticit.domain.Reservation;
import com.synergisticit.service.ReservationService;
import com.synergisticit.validation.ReservationValidation;

import jakarta.validation.Valid;

@Controller
public class ReservationController {
	@Autowired ReservationService reservationService;
	/*
	@Autowired ReservationValidation reservationValidation;
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addValidators(reservationValidation);
	}
	*/
	@RequestMapping("/reservationForm")
	public ModelAndView reservationForm(Reservation reservation, Model model) {
		ModelAndView mav = new ModelAndView();
		mav.addObject("reservations", reservationService.findAll());
		return mav;
	}
	
	@RequestMapping("/saveReservation")
	public ModelAndView saveReservation(@Valid @ModelAttribute Reservation reservation, BindingResult br, Model model) {
		ModelAndView mav = new ModelAndView("reservationForm");
		System.out.println(br.hasErrors());
		if(br.hasErrors()) {
			mav.addObject("reservations", reservationService.findAll());
			mav.setViewName("reservationForm");
		}else {
			reservationService.saveReservation(reservation);
			mav.addObject("reservations", reservationService.findAll());
		}
		return mav;
	}
	@RequestMapping("/updateReservation")
	public String updateReservation(Reservation reservation, Model model) {
	reservation  =	reservationService.findReservationByReservationNumber(reservation.getReservationNumber());
	model.addAttribute("reservation",reservation);
	model.addAttribute("reservations",reservationService.findAll());
	
		return "reservationForm";
	}
	@RequestMapping("/deleteReservation")
	public String deleteReservation(Reservation reservation, Model model) {
		reservationService.deleteReservationByReservationNumber(reservation.getReservationNumber());
		return "redirect:reservationForm";
	}
	
	/*
	public void getData(Model model) {
		List<String> airlinesFlights = List.of("United Airlines", "Delta Airlines", "Southwest Airlines", "Alaska Airlines");
		model.addAttribute("airlinesFlights", airlinesFlights);
	}
	*/

}
