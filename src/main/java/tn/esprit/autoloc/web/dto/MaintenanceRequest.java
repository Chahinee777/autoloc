package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Maintenance;
import java.time.LocalDate;

/** Corps de requete pour creer ou modifier une maintenance. */
public record MaintenanceRequest(LocalDate dateDebut, LocalDate dateFin, String description, VehiculeRef vehicule) {

    public Maintenance toEntity() {
        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(dateDebut);
        maintenance.setDateFin(dateFin);
        maintenance.setDescription(description);
        maintenance.setVehicule(vehicule == null ? null : vehicule.toEntity());
        return maintenance;
    }
}
