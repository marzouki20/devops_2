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
import tn.esprit.autoloc.Service.IMaintenanceService;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.web.dto.MaintenanceDto;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;
    private final IVehiculeService vehiculeService;

    public MaintenanceController(IMaintenanceService maintenanceService, IVehiculeService vehiculeService) {
        this.maintenanceService = maintenanceService;
        this.vehiculeService = vehiculeService;
    }

    @PostMapping("/add")
    public MaintenanceDto add(@RequestBody MaintenanceDto maintenance) {
        return MaintenanceDto.from(maintenanceService.add(toEntity(maintenance)));
    }

    @GetMapping
    public List<MaintenanceDto> getAll() {
        return maintenanceService.getAll().stream().map(MaintenanceDto::from).toList();
    }

    @GetMapping("/{id}")
    public MaintenanceDto getById(@PathVariable Long id) {
        return MaintenanceDto.from(maintenanceService.getById(id));
    }

    @PutMapping("/{id}")
    public MaintenanceDto update(@PathVariable Long id, @RequestBody MaintenanceDto maintenance) {
        return MaintenanceDto.from(maintenanceService.update(id, toEntity(maintenance)));
    }

    private Maintenance toEntity(MaintenanceDto dto) {
        Maintenance entity = new Maintenance();
        entity.setIdMaintenance(dto.idMaintenance());
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        entity.setDescription(dto.description());
        entity.setVehicule(vehiculeService.getById(dto.vehiculeId()));
        return entity;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        maintenanceService.delete(id);
    }
}
