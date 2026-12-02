package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ReservationRequestDto;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;

public interface IReservationService {
    List<ReservationResponseDto> retrieveAllReservations();
    ReservationResponseDto retrieveReservation(Long reservationId);
    ReservationResponseDto addReservation(ReservationRequestDto dto);
    void removeReservation(Long reservationId);
    ReservationResponseDto modifyReservation(Long reservationId, ReservationRequestDto dto);

}
