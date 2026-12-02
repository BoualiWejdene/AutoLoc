package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceRequestDto;
import tn.esprit.autoloc.web.dto.MaintenanceResponseDto;

import java.util.List;

@RestController
@AllArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService iMaintenanceService;

    @GetMapping("maintenances")
    public List<MaintenanceResponseDto> getMaintenances() {
        return iMaintenanceService.retrieveAllMaintenances();
    }

    @GetMapping("maintenances/{maintenanceId}")
    public MaintenanceResponseDto getMaintenance(@PathVariable("maintenanceId") Long maintenanceId) {
        return iMaintenanceService.retrieveMaintenance(maintenanceId);
    }

    @PostMapping("addMaintenance")
    public ResponseEntity<Object> addMaintenance(@Valid @RequestBody MaintenanceRequestDto dto,
                                                 BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iMaintenanceService.addMaintenance(dto));
    }

    @DeleteMapping("deleteMaintenance")
    public void removeMaintenance(@RequestParam Long maintenanceId) {
        iMaintenanceService.removeMaintenance(maintenanceId);
    }

    @PutMapping("modifyMaintenance/{maintenanceId}")
    public ResponseEntity<Object> modifyMaintenance(@PathVariable Long maintenanceId,
                                                    @Valid @RequestBody MaintenanceRequestDto dto,
                                                    BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iMaintenanceService.modifyMaintenance(maintenanceId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}


