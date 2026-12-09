package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.NoSuchElementException;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private static final ZoneId ZONE_TUNISIE = ZoneId.of("Africa/Tunis");

    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        Vehicule existing = findById(id);
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(vehicule.getAgence());
        return vehiculeRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Vehicule introuvable avec id: " + id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.getEquipements().add(equipement);   // Vehicule owns the @ManyToMany
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }

    private Equipement findEquipement(Long idEquipement) {
        return equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new NoSuchElementException("Equipement introuvable avec id: " + idEquipement));
    }

    // ===================== Atelier Keyword =====================

    /** 1 - vehicules d'une marque precise. */
    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    /** 2 - vehicules d'une categorie donnee. */
    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    /** 3 - vehicules ayant le statut DISPONIBLE. */
    @Override
    public List<Vehicule> findDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    /** 5 - marque contenant une chaine saisie. */
    @Override
    public List<Vehicule> findByMarqueContenant(String texte) {
        return vehiculeRepository.findByMarqueContaining(texte);
    }

    /** 6 - modele commencant par une chaine saisie. */
    @Override
    public List<Vehicule> findByModeleCommencantPar(String prefixe) {
        return vehiculeRepository.findByModeleStartingWith(prefixe);
    }

    /** 8 - tarif superieur a une valeur (100 DT par defaut cote controller). */
    @Override
    public List<Vehicule> findByTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    /** 9 - tarif inferieur a une valeur (50 DT par defaut cote controller). */
    @Override
    public List<Vehicule> findByTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    /** 10 - tarif superieur ou egal a une valeur (80 DT par defaut cote controller). */
    @Override
    public List<Vehicule> findByTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    /** 11 - marque donnee ET statut DISPONIBLE. */
    @Override
    public List<Vehicule> findByMarqueEtDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    /** 12 - categorie SUV OU BERLINE. */
    @Override
    public List<Vehicule> findSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    /** 13 - marque donnee ET tarif inferieur a une valeur (100 DT par defaut cote controller). */
    @Override
    public List<Vehicule> findByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    /** 17 - vehicules DISPONIBLES, tarif croissant. */
    @Override
    public List<Vehicule> findDisponiblesTriesParTarifCroissant() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    /** 18 - tous les vehicules, tarif decroissant. */
    @Override
    public List<Vehicule> findAllTriesParTarifDecroissant() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    // ===================== Atelier JPQL =====================

    /** 1 - vehicules d'une agence donnee. */
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    /** 3 - nombre de vehicules par agence. */
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    // ===================== Scheduled tasks =====================

    /** Q1 : starts 5 s after startup, then every 60 s. */
    @Scheduled(initialDelay = 5000, fixedRate = 60000)
    public void actualiserEtatVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("[ACTUALISATION] Nombre total de véhicules : {} | Date et heure : {}",
                vehicules.size(), LocalDateTime.now(ZONE_TUNISIE));
    }

    /** Q3 : every Monday at 09:00. */
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        log.info("===== RAPPORT HEBDOMADAIRE DES VÉHICULES =====");
        log.info("Nombre total de véhicules : {}", vehicules.size());
        log.info("Généré le : {}", LocalDateTime.now(ZONE_TUNISIE));
        log.info("==============================================");
    }
}