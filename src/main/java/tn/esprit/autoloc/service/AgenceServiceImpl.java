package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private static final ZoneId ZONE_TUNISIE = ZoneId.of("Africa/Tunis");

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence create(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence update(Long id, Agence agence) {
        Agence existing = findById(id);
        existing.setNom(agence.getNom());
        existing.setVille(agence.getVille());
        existing.setAdresse(agence.getAdresse());
        existing.setTelephone(agence.getTelephone());
        return agenceRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable avec id: " + id));
    }

    @Override
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        // keep the vehicles aside: they can't be saved before the agency exists (id_agence is NOT NULL)
        List<Vehicule> vehicules = new ArrayList<>(agence.getVehicules());
        agence.setVehicules(new ArrayList<>());

        // 1. save the agency
        Agence savedAgence = agenceRepository.save(agence);

        // 2. assign each vehicle to the agency, then save them
        for (Vehicule v : vehicules) {
            v.setAgence(savedAgence);
        }
        List<Vehicule> savedVehicules = vehiculeRepository.saveAll(vehicules);
        savedAgence.getVehicules().addAll(savedVehicules);

        return savedAgence;
    }

    // ===================== Atelier Keyword =====================

    /** 4 - agences d'une ville donnee. */
    @Override
    public List<Agence> findByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    /** 7 - agences dont le nom se termine par une chaine saisie. */
    @Override
    public List<Agence> findByNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWith(suffixe);
    }

    // ===================== Scheduled task =====================

    /** Q2 : 2 minutes after the end of each execution (first run at startup). */
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        log.info("[SUIVI] Nombre total d'agences : {} | Date et heure de vérification : {}",
                agences.size(), LocalDateTime.now(ZONE_TUNISIE));
    }
}