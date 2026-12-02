package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class ClientService implements IClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientResponseDto> retrieveAllClient() {
        return clientMapper.toDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto retrieveClient(Long clientId) {
        return clientMapper.toDto(findClient(clientId));
    }

    @Override
    public ClientResponseDto addClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);
        client.setDateInscription(LocalDate.now());
        return clientMapper.toDto(clientRepository.save(client));
    }

    @Override
    public void removeClient(Long clientId) {
        clientRepository.deleteById(clientId);
    }

    @Override
    public ClientResponseDto modifyClient(Long clientId, ClientRequestDto dto) {
        Client client = findClient(clientId);
        clientMapper.updateEntity(dto, client);
        return clientMapper.toDto(clientRepository.save(client));
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client introuvable avec l'id : " + id));
    }
}