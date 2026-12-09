package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponse;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    /** Aplatit les relations Reservation -> Client et Reservation -> Vehicule. */
    @Mapping(source = "client.nom", target = "clientNom")
    @Mapping(source = "client.prenom", target = "clientPrenom")
    @Mapping(source = "vehicule.marque", target = "vehiculeMarque")
    @Mapping(source = "vehicule.modele", target = "vehiculeModele")
    @Mapping(source = "vehicule.immatriculation", target = "vehiculeImmatriculation")
    ReservationResponse toResponse(Reservation reservation);

    List<ReservationResponse> toResponseList(List<Reservation> reservations);
}