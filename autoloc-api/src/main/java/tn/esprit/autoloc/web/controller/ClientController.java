package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
public class ClientController {

    private final IClientService iClientService;

    @GetMapping("clients")
    public List<ClientResponseDto> getClients() {
        return iClientService.retrieveAllClient();
    }

    @GetMapping("clients/{clientId}")
    public ClientResponseDto getClient(@PathVariable("clientId") Long clientId) {
        return iClientService.retrieveClient(clientId);
    }

    @PostMapping("addClient")
    public ResponseEntity<Object> addClient(@Valid @RequestBody ClientRequestDto dto,
                                            BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(iClientService.addClient(dto));
    }

    @DeleteMapping("deleteClient")
    public void removeClient(@RequestParam Long clientId) {
        iClientService.removeClient(clientId);
    }

    @PutMapping("modifyClient/{clientId}")
    public ResponseEntity<Object> modifyClient(@PathVariable Long clientId,
                                               @Valid @RequestBody ClientRequestDto dto,
                                               BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(extraireErreurs(result));
        }
        return ResponseEntity.ok(iClientService.modifyClient(clientId, dto));
    }

    private List<String> extraireErreurs(BindingResult result) {
        return result.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .toList();
    }
}