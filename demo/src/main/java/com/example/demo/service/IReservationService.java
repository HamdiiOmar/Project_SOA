package com.example.demo.service;

import com.example.demo.entity.Reservation;
import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    Reservation create(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Long id, Reservation reservation);

    void deleteById(Long id);

    Reservation creerReservation(Long clientId, Long vehiculeId, Reservation reservation);

    List<Reservation> afficherReservationparDate(LocalDate date);
}
