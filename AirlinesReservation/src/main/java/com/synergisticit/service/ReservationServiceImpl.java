package com.synergisticit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.Reservation;
import com.synergisticit.repository.ReservationRepository;

@Service
public class ReservationServiceImpl implements ReservationService {
	@Autowired ReservationRepository reservationRepository;

	@Override
	public Reservation saveReservation(Reservation reservation) {
		
		return reservationRepository.save(reservation);
	}

	@Override
	public List<Reservation> findAll() {
		
		return reservationRepository.findAll();
	}

	@Override
	public Reservation findReservationByReservationNumber(Long reservationNumber) {
		
		return reservationRepository.findReservationByReservationNumber(reservationNumber);
	}

	@Override
	public Reservation updateReservationByReservationNumber(Long reservationNumber) {
		
		return reservationRepository.findReservationByReservationNumber(reservationNumber);
	}

	@Override
	public void deleteReservationByReservationNumber(Long reservationNumber) {
		reservationRepository.deleteReservationByReservationNumber(reservationNumber);
		
	}

}
