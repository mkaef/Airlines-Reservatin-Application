package com.synergisticit.service;

import java.util.List;

import com.synergisticit.domain.Airport;

public interface AirportService {
	Airport saveAirport(Airport airport);
	Airport getAirportById(Long airport);
	List<Airport>getAllAirport();
	Airport getAirportByCode(String airportCode);
	Airport getAirportByName(String airportName);
	void deleteById(Long airportId);

}
