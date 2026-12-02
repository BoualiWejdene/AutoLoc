package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeRequestDto;
import tn.esprit.autoloc.web.dto.VehiculeResponseDto;

import java.util.List;

@RestController
@AllArgsConstructor
public class VehiculeController {
    private final IVehiculeService iVehiculeService;

    @GetMapping("vehicules")
    public List<VehiculeResponseDto> getVehicules() {
        return iVehiculeService.retrieveAllVehicules();
    }

    @GetMapping("vehicules/{vehiculeId}")
    public VehiculeResponseDto getVehicule(@PathVariable("vehiculeId") Long vehiculeId) {
        return iVehiculeService.retrieveVehicule(vehiculeId);
    }

    @PostMapping("addVehicule")
    public ResponseEntity<Object> addVehicule(@Valid @RequestBody VehiculeRequestDto dto,
                                              BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeService.addVehicule(dto));
    }

    @DeleteMapping("deleteVehicule")
    public void removeVehicule(@RequestParam Long vehiculeId) {
        iVehiculeService.removeVehicule(vehiculeId);
    }

    @PutMapping("modifyVehicule/{vehiculeId}")
    public ResponseEntity<Object> modifyVehicule(@PathVariable Long vehiculeId,
                                                 @Valid @RequestBody VehiculeRequestDto dto,
                                                 BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iVehiculeService.modifyVehicule(vehiculeId, dto));
    }

    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public VehiculeResponseDto affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public VehiculeResponseDto affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public VehiculeResponseDto desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}

