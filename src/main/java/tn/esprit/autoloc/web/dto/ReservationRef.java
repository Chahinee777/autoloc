package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Reservation;

/** Reference a un(e) Reservation existant(e) : { "idReservation": 1 }. */
public record ReservationRef(Long idReservation) {

    public Reservation toEntity() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(idReservation);
        return reservation;
    }
}
