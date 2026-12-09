package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Equipement;

/** Corps de requete pour creer ou modifier un equipement. */
public record EquipementRequest(String libelle) {

    public Equipement toEntity() {
        Equipement equipement = new Equipement();
        equipement.setLibelle(libelle);
        return equipement;
    }
}
