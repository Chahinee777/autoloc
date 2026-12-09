package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientRequest;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

    private static final ZoneId ZONE_TUNISIE = ZoneId.of("Africa/Tunis");

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    @Transactional
    public ClientResponseDto create(ClientRequest request) {
        Client client = clientMapper.toEntity(request);
        client.setDateInscription(LocalDate.now(ZONE_TUNISIE));
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    @Transactional
    public ClientResponseDto update(Long id, ClientRequest request) {
        Client existing = findEntity(id);
        clientMapper.updateEntity(request, existing);
        return clientMapper.toResponseDto(clientRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public ClientResponseDto findById(Long id) {
        return clientMapper.toResponseDto(findEntity(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientResponseDto> findAll() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    private Client findEntity(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client introuvable avec id: " + id));
    }
}