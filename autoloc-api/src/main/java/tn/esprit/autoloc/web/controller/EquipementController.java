package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.EquipementRequestDto;
import tn.esprit.autoloc.web.dto.EquipementResponseDto;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@AllArgsConstructor
public class EquipementController {

    private final IEquipementService iEquipementService;

    @GetMapping("equipements")
    public List<EquipementResponseDto> getEquipements() {
        return iEquipementService.retrieveAllEquipements();
    }

    @GetMapping("equipements/{equipementId}")
    public EquipementResponseDto getEquipement(@PathVariable("equipementId") Long equipementId) {
        return iEquipementService.retrieveEquipement(equipementId);
    }

    @PostMapping("addEquipement")
    public ResponseEntity<Object> addEquipement(@Valid @RequestBody EquipementRequestDto dto,
                                                BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iEquipementService.addEquipement(dto));
    }

    @DeleteMapping("deleteEquipement")
    public void removeEquipement(@RequestParam Long equipementId) {
        iEquipementService.removeEquipement(equipementId);
    }

    @PutMapping("modifyEquipement/{equipementId}")
    public ResponseEntity<Object> modifyEquipement(@PathVariable Long equipementId,
                                                   @Valid @RequestBody EquipementRequestDto dto,
                                                   BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iEquipementService.modifyEquipement(equipementId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}