package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.PaiementRequestDto;
import tn.esprit.autoloc.web.dto.PaiementResponseDto;

import java.util.List;

public interface IPaiementService {
    List<PaiementResponseDto> retrieveAllPaiements();
    PaiementResponseDto retrievePaiement(Long paiementId);
    PaiementResponseDto addPaiement(PaiementRequestDto dto);
    void removePaiement(Long paiementId);
    PaiementResponseDto modifyPaiement(Long paiementId, PaiementRequestDto dto);
}
