package com.synergisticit.service;

import java.util.List;

import com.synergisticit.domain.Reservation;

public interface ReservationService {
    Reservation saveReservation(Reservation reservation);
    List<Reservation>findAll();
    Reservation findReservationByReservationNumber(Long reservationNumber);
    Reservation updateReservationByReservationNumber(Long reservationNumber);
    void deleteReservationByReservationNumber(Long reservationNumber);
    
}
