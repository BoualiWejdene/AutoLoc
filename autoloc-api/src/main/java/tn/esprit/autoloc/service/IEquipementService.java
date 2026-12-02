package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.EquipementRequestDto;
import tn.esprit.autoloc.web.dto.EquipementResponseDto;

import java.util.List;
public interface IEquipementService {
    List<EquipementResponseDto> retrieveAllEquipements();

    EquipementResponseDto retrieveEquipement(Long equipementId);

    EquipementResponseDto addEquipement(EquipementRequestDto dto);

    void removeEquipement(Long equipementId);

    EquipementResponseDto modifyEquipement(Long equipementId, EquipementRequestDto dto);
}
