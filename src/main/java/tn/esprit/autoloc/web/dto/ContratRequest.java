package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Contrat;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Corps de requete pour creer ou modifier un contrat. */
public record ContratRequest(LocalDate dateSignature, BigDecimal montantTotal, boolean valide, ReservationRef reservation) {

    public Contrat toEntity() {
        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(montantTotal);
        contrat.setValide(valide);
        contrat.setReservation(reservation == null ? null : reservation.toEntity());
        return contrat;
    }
}
