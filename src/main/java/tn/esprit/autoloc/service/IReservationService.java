package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;

import java.util.List;
import java.time.LocalDate;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation update(Long id, Reservation reservation);
    void delete(Long id);
    Reservation findById(Long id);
    List<Reservation> findAll();

    // ---------- Atelier Keyword ----------
    List<Reservation> findByDateDebutApres(LocalDate date);   // 14
    List<Reservation> findByDateFinAvant(LocalDate date);     // 15

    // ---------- Atelier JPQL ----------
    List<Reservation> getReservationsByClient(Long idClient);   // 2
    List<Object[]> countReservationsByClient();                 // 4
}