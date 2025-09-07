package com.synergisticit.service;

import java.util.List;

import com.synergisticit.domain.Passenger;

public interface PassengerService {
	Passenger save(Passenger passenger);
	Passenger findById(Long passengerId);
	List<Passenger>findAllPassengers();
	Passenger updateById(Long passengerId);
	void deleteById(Long passengerId);

}
