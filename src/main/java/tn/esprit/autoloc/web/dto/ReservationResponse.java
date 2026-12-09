package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

/** Donnees retournees pour une reservation : infos essentielles de la reservation, du client et du vehicule. */
public record ReservationResponse(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        String clientNom,
        String clientPrenom,
        String vehiculeMarque,
        String vehiculeModele,
        String vehiculeImmatriculation) {
}