package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.EmployeRequestDto;
import tn.esprit.autoloc.web.dto.EmployeResponseDto;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;


@RestController
@AllArgsConstructor
public class EmployeController {

    private final IEmployeService iEmployeService;

    @GetMapping("employes")
    public List<EmployeResponseDto> getEmployes() {
        return iEmployeService.retrieveAllEmployes();
    }

    @GetMapping("employes/{employeId}")
    public EmployeResponseDto getEmploye(@PathVariable("employeId") Long employeId) {
        return iEmployeService.retrieveEmploye(employeId);
    }

    @PostMapping("addEmploye")
    public ResponseEntity<Object> addEmploye(@Valid @RequestBody EmployeRequestDto dto,
                                             BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iEmployeService.addEmploye(dto));
    }

    @DeleteMapping("deleteEmploye")
    public void removeEmploye(@RequestParam Long employeId) {
        iEmployeService.removeEmploye(employeId);
    }

    @PutMapping("modifyEmploye/{employeId}")
    public ResponseEntity<Object> modifyEmploye(@PathVariable Long employeId,
                                                @Valid @RequestBody EmployeRequestDto dto,
                                                BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iEmployeService.modifyEmploye(employeId, dto));
    }

    @PutMapping("/affecterEmploye/{idEmploye}/{idAgence}")
    public EmployeResponseDto affecterEmploye(@PathVariable Long idEmploye, @PathVariable Long idAgence) {
        return iEmployeService.affecterEmploye(idEmploye, idAgence);
    }

    @PutMapping("/desaffecterEmploye/{idEmploye}")
    public EmployeResponseDto desaffecterEmploye(@PathVariable Long idEmploye) {
        return iEmployeService.desaffecterEmploye(idEmploye);
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}