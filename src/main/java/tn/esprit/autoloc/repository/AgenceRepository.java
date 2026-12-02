package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // 4 - agences d'une ville donnee
    List<Agence> findByVille(String ville);

    // 7 - nom se terminant par une chaine
    List<Agence> findByNomEndingWith(String suffixe);
}
