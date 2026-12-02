package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementRequestDto;
import tn.esprit.autoloc.web.dto.EquipementResponseDto;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.EquipementRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class EquipementService implements IEquipementService {

    private final EquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    @Override
    public List<EquipementResponseDto> retrieveAllEquipements() {
        return equipementMapper.toDtoList(equipementRepository.findAll());
    }

    @Override
    public EquipementResponseDto retrieveEquipement(Long equipementId) {
        return equipementMapper.toDto(findEquipement(equipementId));
    }

    @Override
    public EquipementResponseDto addEquipement(EquipementRequestDto dto) {
        Equipement equipement = equipementMapper.toEntity(dto);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    @Override
    public void removeEquipement(Long equipementId) {
        equipementRepository.deleteById(equipementId);
    }

    @Override
    public EquipementResponseDto modifyEquipement(Long equipementId, EquipementRequestDto dto) {
        Equipement equipement = findEquipement(equipementId);
        equipementMapper.updateEntity(dto, equipement);
        return equipementMapper.toDto(equipementRepository.save(equipement));
    }

    private Equipement findEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Equipement introuvable avec l'id : " + id));
    }
}