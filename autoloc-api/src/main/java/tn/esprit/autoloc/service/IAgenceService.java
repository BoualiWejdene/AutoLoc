package tn.esprit.autoloc.service;


import tn.esprit.autoloc.dto.AgenceRequestDto;
import tn.esprit.autoloc.dto.AgenceResponseDto;

import java.util.List;

public interface IAgenceService {
    List<AgenceResponseDto> retrieveAllAgences();

    AgenceResponseDto retrieveAgence(Long agenceId);

    AgenceResponseDto addAgence(AgenceRequestDto dto);

    void removeAgence(Long agenceId);

    AgenceResponseDto modifyAgence(Long agenceId, AgenceRequestDto dto);
}
