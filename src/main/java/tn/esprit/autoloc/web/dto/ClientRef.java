package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Client;

/** Reference a un(e) Client existant(e) : { "idClient": 1 }. */
public record ClientRef(Long idClient) {

    public Client toEntity() {
        Client client = new Client();
        client.setIdClient(idClient);
        return client;
    }
}
