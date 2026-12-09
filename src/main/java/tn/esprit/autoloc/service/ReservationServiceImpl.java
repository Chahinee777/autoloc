package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.web.dto.ReservationResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public Reservation create(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation update(Long id, Reservation reservation) {
        Reservation existing = findEntity(id);
        existing.setDateDebut(reservation.getDateDebut());
        existing.setDateFin(reservation.getDateFin());
        existing.setStatut(reservation.getStatut());
        existing.setVehicule(reservation.getVehicule());
        existing.setClient(reservation.getClient());
        return reservationRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        reservationRepository.deleteById(id);
    }

    // ===================== Consultation (DTO) =====================

    @Override
    @Transactional(readOnly = true)
    public ReservationResponse findById(Long id) {
        return reservationMapper.toResponse(findEntity(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> findAll() {
        return reservationMapper.toResponseList(reservationRepository.findAll());
    }

    // ===================== Atelier Keyword =====================

    /** 14 - reservations dont la date de debut est posterieure a une date. */
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> findByDateDebutApres(LocalDate date) {
        return reservationMapper.toResponseList(reservationRepository.findByDateDebutAfter(date));
    }

    /** 15 - reservations dont la date de fin est anterieure a une date. */
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> findByDateFinAvant(LocalDate date) {
        return reservationMapper.toResponseList(reservationRepository.findByDateFinBefore(date));
    }

    // ===================== Atelier JPQL =====================

    /** 2 - reservations d'un client donne. */
    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponse> getReservationsByClient(Long idClient) {
        return reservationMapper.toResponseList(reservationRepository.getReservationsByClient(idClient));
    }

    /** 4 - nombre de reservations par client. */
    @Override
    public List<Object[]> countReservationsByClient() {
        return reservationRepository.countReservationsByClient();
    }

    private Reservation findEntity(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Reservation introuvable avec id: " + id));
    }
}