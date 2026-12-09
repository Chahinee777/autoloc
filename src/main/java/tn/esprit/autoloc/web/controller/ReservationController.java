package tn.esprit.autoloc.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationRequest;
import tn.esprit.autoloc.web.dto.ReservationResponse;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;

    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody ReservationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.create(request.toEntity()));
    }

    // ===================== Consultation (DTO) =====================

    // GET /api/reservations
    @GetMapping
    public List<ReservationResponse> findAll() {
        return reservationService.findAll();
    }

    // GET /api/reservations/{id}
    @GetMapping("/{id}")
    public ReservationResponse findById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    // GET /api/reservations/client/{idClient}
    @GetMapping("/client/{idClient}")
    public List<ReservationResponse> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody ReservationRequest request) {
        return reservationService.update(id, request.toEntity());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ===================== Atelier Keyword =====================

    // 14  ex : /api/reservations/debut-apres?date=2026-05-01
    @GetMapping("/debut-apres")
    public List<ReservationResponse> findByDateDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutApres(date);
    }

    // 15  ex : /api/reservations/fin-avant?date=2026-04-01
    @GetMapping("/fin-avant")
    public List<ReservationResponse> findByDateFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinAvant(date);
    }

    // ===================== Atelier JPQL =====================

    // 4  -> [[idClient, nom, prenom, nombre], ...]
    @GetMapping("/count-par-client")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}