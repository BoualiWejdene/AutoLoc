package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementRequestDto;
import tn.esprit.autoloc.web.dto.PaiementResponseDto;

import java.util.List;


@RestController
@AllArgsConstructor
public class PaiementController {
    private final IPaiementService iPaiementService;

    @GetMapping("paiements")
    public List<PaiementResponseDto> getPaiements() {
        return iPaiementService.retrieveAllPaiements();
    }

    @GetMapping("paiements/{paiementId}")
    public PaiementResponseDto getPaiement(@PathVariable("paiementId") Long paiementId) {
        return iPaiementService.retrievePaiement(paiementId);
    }

    @PostMapping("addPaiement")
    public ResponseEntity<Object> addPaiement(@Valid @RequestBody PaiementRequestDto dto,
                                              BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iPaiementService.addPaiement(dto));
    }

    @DeleteMapping("deletePaiement")
    public void removePaiement(@RequestParam Long paiementId) {
        iPaiementService.removePaiement(paiementId);
    }

    @PutMapping("modifyPaiement/{paiementId}")
    public ResponseEntity<Object> modifyPaiement(@PathVariable Long paiementId,
                                                 @Valid @RequestBody PaiementRequestDto dto,
                                                 BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iPaiementService.modifyPaiement(paiementId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}

