package tn.esprit.autoloc.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementRequestDto;
import tn.esprit.autoloc.web.dto.PaiementResponseDto;


import java.util.List;

@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementRequestDto dto);

    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementResponseDto toDto(Paiement paiement);

    List<PaiementResponseDto> toDtoList(List<Paiement> paiements);

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(PaiementRequestDto dto, @MappingTarget Paiement paiement);
}




