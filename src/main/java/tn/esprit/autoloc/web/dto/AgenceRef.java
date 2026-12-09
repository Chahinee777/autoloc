package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Agence;

/** Reference a un(e) Agence existant(e) : { "idAgence": 1 }. */
public record AgenceRef(Long idAgence) {

    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setIdAgence(idAgence);
        return agence;
    }
}
