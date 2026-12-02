package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratRequestDto;
import tn.esprit.autoloc.web.dto.ContratResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratRequestDto dto);

    @Mapping(target = "idReservation", source = "reservation.idReservation")
    ContratResponseDto toDto(Contrat contrat);

    List<ContratResponseDto> toDtoList(List<Contrat> contrats);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    void updateEntity(ContratRequestDto dto, @MappingTarget Contrat contrat);
}