package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;

/** Corps de requete pour creer ou modifier un employe. */
public record EmployeRequest(String nom, String prenom, RoleEmploye role, AgenceRef agence) {

    public Employe toEntity() {
        Employe employe = new Employe();
        employe.setNom(nom);
        employe.setPrenom(prenom);
        employe.setRole(role);
        employe.setAgence(agence == null ? null : agence.toEntity());
        return employe;
    }
}
