package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ClientRequest;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    ClientResponseDto create(ClientRequest request);
    ClientResponseDto update(Long id, ClientRequest request);
    void delete(Long id);
    ClientResponseDto findById(Long id);
    List<ClientResponseDto> findAll();
}