package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponse;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation update(Long id, Reservation reservation);
    void delete(Long id);
    ReservationResponse findById(Long id);
    List<ReservationResponse> findAll();

    // ---------- Atelier Keyword ----------
    List<ReservationResponse> findByDateDebutApres(LocalDate date);   // 14
    List<ReservationResponse> findByDateFinAvant(LocalDate date);     // 15

    // ---------- Atelier JPQL ----------
    List<ReservationResponse> getReservationsByClient(Long idClient);   // 2
    List<Object[]> countReservationsByClient();                         // 4
}