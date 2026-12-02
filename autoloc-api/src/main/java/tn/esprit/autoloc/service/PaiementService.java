package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;

import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.PaiementRepository;
import tn.esprit.autoloc.web.dto.PaiementRequestDto;
import tn.esprit.autoloc.web.dto.PaiementResponseDto;

import java.util.List;
import java.util.NoSuchElementException;
@Service
@AllArgsConstructor
public class PaiementService implements IPaiementService {

    private final PaiementRepository paiementRepository;
    private final ContratRepository contratRepository;
    private final PaiementMapper paiementMapper;

    @Override
    public List<PaiementResponseDto> retrieveAllPaiements() {
        return paiementMapper.toDtoList(paiementRepository.findAll());
    }

    @Override
    public PaiementResponseDto retrievePaiement(Long paiementId) {
        return paiementMapper.toDto(findPaiement(paiementId));
    }

    @Override
    public PaiementResponseDto addPaiement(PaiementRequestDto dto) {
        Paiement paiement = paiementMapper.toEntity(dto);
        paiement.setContrat(findContrat(dto.getIdContrat()));
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    @Override
    public void removePaiement(Long paiementId) {
        paiementRepository.deleteById(paiementId);
    }

    @Override
    public PaiementResponseDto modifyPaiement(Long paiementId, PaiementRequestDto dto) {
        Paiement paiement = findPaiement(paiementId);
        paiementMapper.updateEntity(dto, paiement);
        paiement.setContrat(findContrat(dto.getIdContrat()));
        return paiementMapper.toDto(paiementRepository.save(paiement));
    }

    private Paiement findPaiement(Long id) {
        return paiementRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Paiement introuvable avec l'id : " + id));
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Contrat introuvable avec l'id : " + id));
    }
}