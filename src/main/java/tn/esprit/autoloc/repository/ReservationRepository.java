package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // 14 - date de debut posterieure a une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15 - date de fin anterieure a une date
    List<Reservation> findByDateFinBefore(LocalDate date);

    // ---------- Atelier JPQL ----------

    // 2 - reservations d'un client donne
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // 4 - nombre de reservations par client : [idClient, nom, prenom, nombre] (clients a 0 reservation inclus)
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
