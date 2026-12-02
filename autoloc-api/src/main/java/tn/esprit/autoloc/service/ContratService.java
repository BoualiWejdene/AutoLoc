package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ContratRequestDto;
import tn.esprit.autoloc.web.dto.ContratResponseDto;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.ReservationRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class ContratService implements IContratService {

    private final ContratRepository contratRepository;
    private final ReservationRepository reservationRepository;
    private final ContratMapper contratMapper;

    @Override
    public List<ContratResponseDto> retrieveAllContrats() {
        return contratMapper.toDtoList(contratRepository.findAll());
    }

    @Override
    public ContratResponseDto retrieveContrat(Long contratId) {
        return contratMapper.toDto(findContrat(contratId));
    }

    @Override
    public ContratResponseDto addContrat(ContratRequestDto dto) {
        Contrat contrat = contratMapper.toEntity(dto);
        contrat.setReservation(findReservation(dto.getIdReservation()));
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    public void removeContrat(Long contratId) {
        contratRepository.deleteById(contratId);
    }

    @Override
    public ContratResponseDto modifyContrat(Long contratId, ContratRequestDto dto) {
        Contrat contrat = findContrat(contratId);
        contratMapper.updateEntity(dto, contrat);
        contrat.setReservation(findReservation(dto.getIdReservation()));
        return contratMapper.toDto(contratRepository.save(contrat));
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Contrat introuvable avec l'id : " + id));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Reservation introuvable avec l'id : " + id));
    }
}