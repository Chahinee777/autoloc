package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule update(Long id, Vehicule vehicule);
    void delete(Long id);
    Vehicule findById(Long id);
    List<Vehicule> findAll();

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ---------- Atelier Keyword ----------
    List<Vehicule> findByMarque(String marque);                                    // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);                   // 2
    List<Vehicule> findDisponibles();                                              // 3
    List<Vehicule> findByMarqueContenant(String texte);                            // 5
    List<Vehicule> findByModeleCommencantPar(String prefixe);                      // 6
    List<Vehicule> findByTarifSuperieurA(BigDecimal tarif);                        // 8
    List<Vehicule> findByTarifInferieurA(BigDecimal tarif);                        // 9
    List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal tarif);                  // 10
    List<Vehicule> findByMarqueEtDisponible(String marque);                        // 11
    List<Vehicule> findSuvOuBerline();                                             // 12
    List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal tarif); // 13
    List<Vehicule> findDisponiblesTriesParTarifCroissant();                        // 17
    List<Vehicule> findAllTriesParTarifDecroissant();                              // 18

    // ---------- Atelier JPQL ----------
    List<Vehicule> getVehiculesByAgence(Long idAgence);   // 1
    List<Object[]> countVehiculesByAgence();              // 3
}
