package com.synergisticit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.Flight;
import com.synergisticit.repository.FlightRepository;
@Service

public class FlightServiceImpl implements FlightService{
	@Autowired FlightRepository flightRepository;

	@Override
	public Flight saveFlight(Flight flight) {
		
		return flightRepository.save(flight);
	}

	@Override
	public Flight getFlightById(Long flightId) {
		
		return flightRepository.getById(flightId);
	}

	@Override
	public List<Flight> getAllFlights() {
		
		return flightRepository.findAll();
	}

	@Override
	public Flight updateById(Long flightId) {
		
		return flightRepository.findById(flightId).get();
	}

	@Override
	public void deleteById(Long flightId) {
		flightRepository.deleteById(flightId);
		
	}

}
