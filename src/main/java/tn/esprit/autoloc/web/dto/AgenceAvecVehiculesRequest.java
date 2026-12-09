package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Agence;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** Corps de requete pour creer ou modifier une agence avec ses vehicules. */
public record AgenceAvecVehiculesRequest(String nom, String ville, String adresse, String telephone, List<VehiculeRequest> vehicules) {

    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);
        if (vehicules != null) {
            agence.setVehicules(vehicules.stream()
                    .map(VehiculeRequest::toEntity)
                    .collect(Collectors.toCollection(ArrayList::new)));
        }
        return agence;
    }
}
