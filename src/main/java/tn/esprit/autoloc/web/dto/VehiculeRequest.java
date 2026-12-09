package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import java.math.BigDecimal;

/** Corps de requete pour creer ou modifier un vehicule. */
public record VehiculeRequest(String immatriculation, String marque, String modele, CategorieVehicule categorie, BigDecimal tarifJournalier, StatutVehicule statut, AgenceRef agence) {

    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele(modele);
        vehicule.setCategorie(categorie);
        vehicule.setTarifJournalier(tarifJournalier);
        vehicule.setStatut(statut);
        vehicule.setAgence(agence == null ? null : agence.toEntity());
        return vehicule;
    }
}
