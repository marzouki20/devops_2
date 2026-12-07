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
import tn.esprit.autoloc.Service.IEmployeService;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.Service.IAgenceService;
import tn.esprit.autoloc.web.dto.EmployeDto;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final IEmployeService employeService;
    private final IAgenceService agenceService;

    public EmployeController(IEmployeService employeService, IAgenceService agenceService) {
        this.employeService = employeService;
        this.agenceService = agenceService;
    }

    @PostMapping("/add")
    public EmployeDto add(@RequestBody EmployeDto employe) {
        return EmployeDto.from(employeService.add(toEntity(employe)));
    }

    @GetMapping
    public List<EmployeDto> getAll() {
        return employeService.getAll().stream().map(EmployeDto::from).toList();
    }

    @GetMapping("/{id}")
    public EmployeDto getById(@PathVariable Long id) {
        return EmployeDto.from(employeService.getById(id));
    }

    @PutMapping("/{id}")
    public EmployeDto update(@PathVariable Long id, @RequestBody EmployeDto employe) {
        return EmployeDto.from(employeService.update(id, toEntity(employe)));
    }

    private Employe toEntity(EmployeDto dto) {
        Employe entity = new Employe();
        entity.setIdEmploye(dto.idEmploye());
        entity.setRole(dto.role());
        entity.setAgence(dto.agenceId() == null ? null : agenceService.getById(dto.agenceId()));
        return entity;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        employeService.delete(id);
    }
}
