package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ContratRequestDto;
import tn.esprit.autoloc.web.dto.ContratResponseDto;

import java.util.List;
public interface IContratService {

    List<ContratResponseDto> retrieveAllContrats();

    ContratResponseDto retrieveContrat(Long contratId);

    ContratResponseDto addContrat(ContratRequestDto dto);

    void removeContrat(Long contratId);

    ContratResponseDto modifyContrat(Long contratId, ContratRequestDto dto);
}
