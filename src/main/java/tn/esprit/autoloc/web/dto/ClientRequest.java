package tn.esprit.autoloc.web.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Donnees recues pour creer ou modifier un client.
 * Nom et prenom obligatoires ; email et telephone facultatifs.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record ClientRequest(
        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 50, message = "Le nom ne doit pas depasser 50 caracteres")
        String nom,

        @NotBlank(message = "Le prenom est obligatoire")
        @Size(max = 50, message = "Le prenom ne doit pas depasser 50 caracteres")
        String prenom,

        @Email(message = "Format d'email invalide")
        @Size(max = 100, message = "L'email ne doit pas depasser 100 caracteres")
        String email,

        @Size(max = 20, message = "Le telephone ne doit pas depasser 20 caracteres")
        String telephone) {
}