package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceRequest;
import tn.esprit.autoloc.web.dto.AgenceAvecVehiculesRequest;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    public ResponseEntity<Agence> create(@RequestBody AgenceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.create(request.toEntity()));
    }

    @PostMapping("/avec-vehicules")
    public ResponseEntity<Agence> ajouterAgenceEtAffecterVehicules(@RequestBody AgenceAvecVehiculesRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(agenceService.ajouterAgenceEtAffecterVehicules(request.toEntity()));
    }

    @GetMapping
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/{id}")
    public Agence findById(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PutMapping("/{id}")
    public Agence update(@PathVariable Long id, @RequestBody AgenceRequest request) {
        return agenceService.update(id, request.toEntity());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        agenceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== Atelier Keyword =====================

    // 4
    @GetMapping("/ville/{ville}")
    public List<Agence> findByVille(@PathVariable String ville) {
        return agenceService.findByVille(ville);
    }

    // 7
    @GetMapping("/nom-se-terminant-par/{suffixe}")
    public List<Agence> findByNomSeTerminantPar(@PathVariable String suffixe) {
        return agenceService.findByNomSeTerminantPar(suffixe);
    }
}
