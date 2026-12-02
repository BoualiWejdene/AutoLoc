package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.ContratRequestDto;
import tn.esprit.autoloc.web.dto.ContratResponseDto;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@AllArgsConstructor
public class ContratController {

    private final IContratService iContratService;

    @GetMapping("contrats")
    public List<ContratResponseDto> getContrats() {
        return iContratService.retrieveAllContrats();
    }

    @GetMapping("contrats/{contratId}")
    public ContratResponseDto getContrat(@PathVariable("contratId") Long contratId) {
        return iContratService.retrieveContrat(contratId);
    }

    @PostMapping("addContrat")
    public ResponseEntity<Object> addContrat(@Valid @RequestBody ContratRequestDto dto,
                                             BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iContratService.addContrat(dto));
    }

    @DeleteMapping("deleteContrat")
    public void removeContrat(@RequestParam Long contratId) {
        iContratService.removeContrat(contratId);
    }

    @PutMapping("modifyContrat/{contratId}")
    public ResponseEntity<Object> modifyContrat(@PathVariable Long contratId,
                                                @Valid @RequestBody ContratRequestDto dto,
                                                BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iContratService.modifyContrat(contratId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}