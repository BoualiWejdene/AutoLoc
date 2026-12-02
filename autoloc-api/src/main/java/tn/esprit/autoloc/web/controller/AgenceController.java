package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.AgenceRequestDto;
import tn.esprit.autoloc.web.dto.AgenceResponseDto;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
public class AgenceController {

    private final IAgenceService iAgenceService;

    @GetMapping("agences")
    public List<AgenceResponseDto> getAgences() {
        return iAgenceService.retrieveAllAgences();
    }

    @GetMapping("agences/{agenceId}")
    public AgenceResponseDto getAgence(@PathVariable("agenceId") Long agenceId) {
        return iAgenceService.retrieveAgence(agenceId);
    }

    @PostMapping("addAgence")
    public ResponseEntity<Object> addAgence(@Valid @RequestBody AgenceRequestDto dto,
                                            BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iAgenceService.addAgence(dto));
    }

    @DeleteMapping("deleteAgence")
    public void removeAgence(@RequestParam Long agenceId) {
        iAgenceService.removeAgence(agenceId);
    }

    @PutMapping("modifyAgence/{agenceId}")
    public ResponseEntity<Object> modifyAgence(@PathVariable Long agenceId,
                                               @Valid @RequestBody AgenceRequestDto dto,
                                               BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iAgenceService.modifyAgence(agenceId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}