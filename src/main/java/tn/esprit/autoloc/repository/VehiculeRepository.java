package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ---------- Partie I : recherches simples ----------

    // 1 - vehicules d'une marque precise
    List<Vehicule> findByMarque(String marque);

    // 2 - vehicules d'une categorie donnee
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3 - vehicules ayant un statut donne (DISPONIBLE passe par le service)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ---------- Partie II : recherches partielles ----------

    // 5 - marque contenant une chaine
    List<Vehicule> findByMarqueContaining(String texte);

    // 6 - modele commencant par une chaine
    List<Vehicule> findByModeleStartingWith(String prefixe);

    // ---------- Partie III : comparaisons numeriques ----------

    // 8 - tarif > valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9 - tarif < valeur
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10 - tarif >= valeur
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ---------- Partie IV : combinaison de criteres ----------

    // 11 - marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12 - categorie OU categorie
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13 - marque ET tarif < valeur
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ---------- Partie VI : tri ----------

    // 17 - statut donne, tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18 - tous les vehicules, tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // ---------- Atelier JPQL ----------

    // 1 - vehicules d'une agence donnee
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // 3 - nombre de vehicules par agence : [idAgence, nom, nombre] (agences a 0 vehicule incluses)
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
