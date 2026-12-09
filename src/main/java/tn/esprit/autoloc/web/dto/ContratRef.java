package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Contrat;

/** Reference a un(e) Contrat existant(e) : { "idContrat": 1 }. */
public record ContratRef(Long idContrat) {

    public Contrat toEntity() {
        Contrat contrat = new Contrat();
        contrat.setIdContrat(idContrat);
        return contrat;
    }
}
