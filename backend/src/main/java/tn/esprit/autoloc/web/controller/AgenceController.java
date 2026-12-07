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
import tn.esprit.autoloc.Service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceDto;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final IAgenceService agenceService;

    public AgenceController(IAgenceService agenceService) {
        this.agenceService = agenceService;
    }

    @PostMapping("/add")
    public AgenceDto add(@RequestBody AgenceDto agence) {
        return AgenceDto.from(agenceService.add(agence.toEntity()));
    }

    @GetMapping
    public List<AgenceDto> getAll() {
        return agenceService.getAll().stream().map(AgenceDto::from).toList();
    }

    @GetMapping("/{id}")
    public AgenceDto getById(@PathVariable Long id) {
        return AgenceDto.from(agenceService.getById(id));
    }

    @PutMapping("/{id}")
    public AgenceDto update(@PathVariable Long id, @RequestBody AgenceDto agence) {
        return AgenceDto.from(agenceService.update(id, agence.toEntity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        agenceService.delete(id);
    }
}
