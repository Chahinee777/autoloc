package tn.esprit.autoloc.web.dto;

/** Donnees retournees pour un client : identifiant, nom, prenom et telephone. */
public record ClientResponseDto(Long idClient, String nom, String prenom, String telephone) {
}