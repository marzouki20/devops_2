package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.Service.IClientService;
import tn.esprit.autoloc.web.dto.ClientDto;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    public ClientController(IClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping("/add")
    public ClientDto add(@RequestBody ClientDto client) {
        return ClientDto.from(clientService.add(client.toEntity()));
    }

    @GetMapping
    public List<ClientDto> getAll() {
        return clientService.getAll().stream().map(ClientDto::from).toList();
    }

    @GetMapping("/{id}")
    public ClientDto getById(@PathVariable Long id) {
        return ClientDto.from(clientService.getById(id));
    }

    @PutMapping("/{id}")
    public ClientDto update(@PathVariable Long id, @RequestBody ClientDto client) {
        return ClientDto.from(clientService.update(id, client.toEntity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        clientService.delete(id);
    }
}
