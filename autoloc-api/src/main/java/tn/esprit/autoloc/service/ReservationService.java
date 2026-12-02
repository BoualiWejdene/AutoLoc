package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.web.dto.ReservationRequestDto;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class ReservationService implements IReservationService {
    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public List<ReservationResponseDto> retrieveAllReservations() {
        return reservationMapper.toDtoList(reservationRepository.findAll());
    }

    @Override
    public ReservationResponseDto retrieveReservation(Long reservationId) {
        return reservationMapper.toDto(findReservation(reservationId));
    }

    @Override
    public ReservationResponseDto addReservation(ReservationRequestDto dto) {
        Reservation reservation = reservationMapper.toEntity(dto);
        reservation.setVehicule(findVehicule(dto.getIdVehicule()));
        reservation.setClient(findClient(dto.getIdClient()));
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    public void removeReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }

    @Override
    public ReservationResponseDto modifyReservation(Long reservationId, ReservationRequestDto dto) {
        Reservation reservation = findReservation(reservationId);
        reservationMapper.updateEntity(dto, reservation);
        reservation.setVehicule(findVehicule(dto.getIdVehicule()));
        reservation.setClient(findClient(dto.getIdClient()));
        return reservationMapper.toDto(reservationRepository.save(reservation));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Réservation introuvable avec l'id : " + id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Véhicule introuvable avec l'id : " + id));
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Client introuvable avec l'id : " + id));
    }
}


