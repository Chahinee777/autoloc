package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequest;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    /** DTO de creation -> entite (numPermis et dateInscription sont geres par le service). */
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "email", qualifiedByName = "blankToNull")
    @Mapping(target = "telephone", qualifiedByName = "blankToNull")
    Client toEntity(ClientRequest request);

    /** Entite -> DTO de reponse (id, nom, prenom, telephone). */
    ClientResponseDto toResponseDto(Client client);

    List<ClientResponseDto> toResponseDtoList(List<Client> clients);

    /** Met a jour une entite existante a partir du DTO (id, permis, date et reservations restent inchanges). */
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "email", qualifiedByName = "blankToNull")
    @Mapping(target = "telephone", qualifiedByName = "blankToNull")
    void updateEntity(ClientRequest request, @MappingTarget Client client);

    /** Une chaine vide ou blanche est enregistree comme NULL (evite les doublons "" sur l'email unique). */
    @Named("blankToNull")
    default String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}