package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeRequest;

import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody VehiculeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(request.toEntity()));
    }

    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody VehiculeRequest request) {
        return vehiculeService.update(id, request.toEntity());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/affecter")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===================== Atelier Keyword =====================

    // 1
    @GetMapping("/marque/{marque}")
    public List<Vehicule> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    // 2
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> findByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    // 3
    @GetMapping("/disponibles")
    public List<Vehicule> findDisponibles() {
        return vehiculeService.findDisponibles();
    }

    // 5
    @GetMapping("/marque-contenant/{texte}")
    public List<Vehicule> findByMarqueContenant(@PathVariable String texte) {
        return vehiculeService.findByMarqueContenant(texte);
    }

    // 6
    @GetMapping("/modele-commencant-par/{prefixe}")
    public List<Vehicule> findByModeleCommencantPar(@PathVariable String prefixe) {
        return vehiculeService.findByModeleCommencantPar(prefixe);
    }

    // 8  (defaut : 100 DT)
    @GetMapping("/tarif-superieur")
    public List<Vehicule> findByTarifSuperieurA(@RequestParam(defaultValue = "100") BigDecimal valeur) {
        return vehiculeService.findByTarifSuperieurA(valeur);
    }

    // 9  (defaut : 50 DT)
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> findByTarifInferieurA(@RequestParam(defaultValue = "50") BigDecimal valeur) {
        return vehiculeService.findByTarifInferieurA(valeur);
    }

    // 10  (defaut : 80 DT)
    @GetMapping("/tarif-superieur-ou-egal")
    public List<Vehicule> findByTarifSuperieurOuEgalA(@RequestParam(defaultValue = "80") BigDecimal valeur) {
        return vehiculeService.findByTarifSuperieurOuEgalA(valeur);
    }

    // 11
    @GetMapping("/marque/{marque}/disponibles")
    public List<Vehicule> findByMarqueEtDisponible(@PathVariable String marque) {
        return vehiculeService.findByMarqueEtDisponible(marque);
    }

    // 12
    @GetMapping("/suv-ou-berline")
    public List<Vehicule> findSuvOuBerline() {
        return vehiculeService.findSuvOuBerline();
    }

    // 13  (defaut : 100 DT)
    @GetMapping("/marque/{marque}/tarif-inferieur")
    public List<Vehicule> findByMarqueEtTarifInferieurA(@PathVariable String marque,
                                                        @RequestParam(defaultValue = "100") BigDecimal valeur) {
        return vehiculeService.findByMarqueEtTarifInferieurA(marque, valeur);
    }

    // 17
    @GetMapping("/disponibles/tri-tarif-croissant")
    public List<Vehicule> findDisponiblesTriesParTarifCroissant() {
        return vehiculeService.findDisponiblesTriesParTarifCroissant();
    }

    // 18
    @GetMapping("/tri-tarif-decroissant")
    public List<Vehicule> findAllTriesParTarifDecroissant() {
        return vehiculeService.findAllTriesParTarifDecroissant();
    }

    // ===================== Atelier JPQL =====================

    // 1
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    // 3  -> [[idAgence, nom, nombre], ...]
    @GetMapping("/count-par-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
