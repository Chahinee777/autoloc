package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.ModePaiement;
import tn.esprit.autoloc.domain.Paiement;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Corps de requete pour creer ou modifier un paiement. */
public record PaiementRequest(BigDecimal montant, LocalDate datePaiement, ModePaiement modePaiement, ContratRef contrat) {

    public Paiement toEntity() {
        Paiement paiement = new Paiement();
        paiement.setMontant(montant);
        paiement.setDatePaiement(datePaiement);
        paiement.setModePaiement(modePaiement);
        paiement.setContrat(contrat == null ? null : contrat.toEntity());
        return paiement;
    }
}
