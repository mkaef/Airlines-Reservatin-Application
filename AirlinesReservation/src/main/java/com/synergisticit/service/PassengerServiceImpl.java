package com.synergisticit.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.Passenger;
import com.synergisticit.repository.PassengerRepository;

@Service
public class PassengerServiceImpl implements PassengerService {
	@Autowired
	PassengerRepository passengerRepository;

	@Override
	public Passenger save(Passenger passenger) {
		
		return passengerRepository.save(passenger);
	}

	@Override
	public Passenger findById(Long passengerId) {
	Optional<Passenger> opt = 	passengerRepository.findById(passengerId);
	if(opt.isPresent()) {
		return opt.get();	
	}
		return null;
	}

	@Override
	public List<Passenger> findAllPassengers() {
		
		return passengerRepository.findAll();
	}

	@Override
	public Passenger updateById(Long passengerId) {
		
		return passengerRepository.getById(passengerId);
	}

	@Override
	public void deleteById(Long passengerId) {
		passengerRepository.deleteById(passengerId);
		
	}

}
