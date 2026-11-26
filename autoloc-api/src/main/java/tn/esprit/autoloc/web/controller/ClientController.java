package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
public class ClientController {

    final IClientService iClientService;

    @GetMapping("clients")
    public List<Client> getClients() {
        return iClientService.retrieveAllClient();
    }

    @GetMapping("clients/{clientId}")
    public Client getClient(@PathVariable("clientId") Long clientId) {
        return iClientService.retrieveClient(clientId);
    }

    @PostMapping("addClient")
    @ResponseStatus(HttpStatus.CREATED)
    public Client addClient(@RequestBody Client c) {
        return iClientService.addClient(c);
    }

    @DeleteMapping("deleteClient")
    public void removeClient(@RequestParam Long clientId) {
        iClientService.removeClient(clientId);
    }

    @PutMapping("modifyClient")
    public Client modifyClient(@RequestBody Client c) {
        return iClientService.modifyClient(c);
    }
}