package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

/** Corps de requete pour creer ou modifier une reservation. */
public record ReservationRequest(LocalDate dateDebut, LocalDate dateFin, StatutReservation statut, VehiculeRef vehicule, ClientRef client) {

    public Reservation toEntity() {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut(statut);
        reservation.setVehicule(vehicule == null ? null : vehicule.toEntity());
        reservation.setClient(client == null ? null : client.toEntity());
        return reservation;
    }
}
