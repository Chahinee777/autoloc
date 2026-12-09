package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Vehicule;

/** Reference a un(e) Vehicule existant(e) : { "idVehicule": 1 }. */
public record VehiculeRef(Long idVehicule) {

    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(idVehicule);
        return vehicule;
    }
}
