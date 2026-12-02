package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceRequestDto;
import tn.esprit.autoloc.web.dto.AgenceResponseDto;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    public List<AgenceResponseDto> retrieveAllAgences() {
        return agenceMapper.toDtoList(agenceRepository.findAll());
    }

    @Override
    public AgenceResponseDto retrieveAgence(Long agenceId) {
        return agenceMapper.toDto(findAgence(agenceId));
    }

    @Override
    public AgenceResponseDto addAgence(AgenceRequestDto dto) {
        Agence agence = agenceMapper.toEntity(dto);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    public void removeAgence(Long agenceId) {
        agenceRepository.deleteById(agenceId);
    }

    @Override
    public AgenceResponseDto modifyAgence(Long agenceId, AgenceRequestDto dto) {
        Agence agence = findAgence(agenceId);
        agenceMapper.updateEntity(dto, agence);
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Agence introuvable avec l'id : " + id));
    }
}