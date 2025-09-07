package com.synergisticit.service;

import java.util.List;

import com.synergisticit.domain.Flight;

public interface FlightService {
	Flight saveFlight(Flight flightId);
	Flight getFlightById(Long flightId);
	List<Flight>getAllFlights();
	Flight updateById(Long flightId);
	void deleteById(Long flightId);

}
