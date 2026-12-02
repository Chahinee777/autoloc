package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;

import java.util.List;
import java.time.LocalDate;

public interface IMaintenanceService {
    Maintenance create(Maintenance maintenance);
    Maintenance update(Long id, Maintenance maintenance);
    void delete(Long id);
    Maintenance findById(Long id);
    List<Maintenance> findAll();

    // ---------- Atelier Keyword ----------
    List<Maintenance> findByDateFinEntre(LocalDate debut, LocalDate fin);   // 16
}
