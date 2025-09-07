package com.synergisticit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.Airport;

import com.synergisticit.repository.AirportRepository;

@Service
public class AirportServiceImpl implements AirportService {
	@Autowired AirportRepository airportRepository;


	@Override
	public Airport saveAirport(Airport airport) {
		
		return airportRepository.save(airport) ;
	}

	@Override
	public Airport getAirportById(Long airport) {
		
		return airportRepository.getById(airport);
	}

	@Override
	public List<Airport> getAllAirport() {
		
		return airportRepository.findAll();
	}

	@Override
	public Airport getAirportByCode(String airportCode) {
		
		return airportRepository.findByAirportCode( airportCode);
	}

	@Override
	public Airport getAirportByName(String airportName) {
		
		return airportRepository.findByAirportName( airportName);
	}

	@Override
	public void deleteById(Long airportId) {
		airportRepository.deleteById(airportId);
		
	}

}
