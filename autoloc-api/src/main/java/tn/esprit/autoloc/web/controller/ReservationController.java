package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationRequestDto;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;
@RestController
@AllArgsConstructor
public class ReservationController {

    private final IReservationService iReservationService;

    @GetMapping("reservations")
    public List<ReservationResponseDto> getReservations() {
        return iReservationService.retrieveAllReservations();
    }

    @GetMapping("reservations/{reservationId}")
    public ReservationResponseDto getReservation(@PathVariable("reservationId") Long reservationId) {
        return iReservationService.retrieveReservation(reservationId);
    }

    @PostMapping("addReservation")
    public ResponseEntity<Object> addReservation(@Valid @RequestBody ReservationRequestDto dto,
                                                 BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iReservationService.addReservation(dto));
    }

    @DeleteMapping("deleteReservation")
    public void removeReservation(@RequestParam Long reservationId) {
        iReservationService.removeReservation(reservationId);
    }

    @PutMapping("modifyReservation/{reservationId}")
    public ResponseEntity<Object> modifyReservation(@PathVariable Long reservationId,
                                                    @Valid @RequestBody ReservationRequestDto dto,
                                                    BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iReservationService.modifyReservation(reservationId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}

