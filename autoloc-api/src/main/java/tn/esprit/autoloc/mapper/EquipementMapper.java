package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementRequestDto;
import tn.esprit.autoloc.web.dto.EquipementResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipementMapper {

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementRequestDto dto);

    EquipementResponseDto toDto(Equipement equipement);

    List<EquipementResponseDto> toDtoList(List<Equipement> equipements);

    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(EquipementRequestDto dto, @MappingTarget Equipement equipement);
}