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
import tn.esprit.autoloc.Service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDto;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final IEquipementService equipementService;

    public EquipementController(IEquipementService equipementService) {
        this.equipementService = equipementService;
    }

    @PostMapping("/add")
    public EquipementDto add(@RequestBody EquipementDto equipement) {
        return EquipementDto.from(equipementService.add(equipement.toEntity()));
    }

    @GetMapping
    public List<EquipementDto> getAll() {
        return equipementService.getAll().stream().map(EquipementDto::from).toList();
    }

    @GetMapping("/{id}")
    public EquipementDto getById(@PathVariable Long id) {
        return EquipementDto.from(equipementService.getById(id));
    }

    @PutMapping("/{id}")
    public EquipementDto update(@PathVariable Long id, @RequestBody EquipementDto equipement) {
        return EquipementDto.from(equipementService.update(id, equipement.toEntity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        equipementService.delete(id);
    }
}
