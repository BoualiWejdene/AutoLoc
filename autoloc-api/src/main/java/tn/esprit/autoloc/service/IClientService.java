package tn.esprit.autoloc.service;


import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    List<ClientResponseDto> retrieveAllClient();

    ClientResponseDto retrieveClient(Long clientId);

    ClientResponseDto addClient(ClientRequestDto dto);

    void removeClient(Long clientId);

    ClientResponseDto modifyClient(Long clientId, ClientRequestDto dto);
}
