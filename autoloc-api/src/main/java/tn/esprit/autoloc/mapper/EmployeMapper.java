package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeRequestDto;
import tn.esprit.autoloc.web.dto.EmployeResponseDto;


import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeMapper {


    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeRequestDto dto);

    @Mapping(target = "nomAgence", source = "agence.nom")
    EmployeResponseDto toDto(Employe employe);

    List<EmployeResponseDto> toDtoList(List<Employe> employes);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeRequestDto dto, @MappingTarget Employe employe);
}
