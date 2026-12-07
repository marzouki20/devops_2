package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.Service.IAgenceService;
import tn.esprit.autoloc.Service.IEquipementService;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.VehiculeDto;

import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final IAgenceService agenceService;
    private final IEquipementService equipementService;

    public VehiculeController(IVehiculeService vehiculeService, IAgenceService agenceService, IEquipementService equipementService) {
        this.vehiculeService = vehiculeService;
        this.agenceService = agenceService;
        this.equipementService = equipementService;
    }

    @PostMapping("/add")
    public VehiculeDto add(@RequestBody VehiculeDto vehicule) {
        return VehiculeDto.from(vehiculeService.add(toEntity(vehicule)));
    }

    @GetMapping
    public List<VehiculeDto> getAll() {
        return vehiculeService.getAll().stream().map(VehiculeDto::from).toList();
    }

    @GetMapping("/{id}")
    public VehiculeDto getById(@PathVariable Long id) {
        return VehiculeDto.from(vehiculeService.getById(id));
    }

    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id, @RequestBody VehiculeDto vehicule) {
        return VehiculeDto.from(vehiculeService.update(id, toEntity(vehicule)));
    }

    private Vehicule toEntity(VehiculeDto dto) {
        Vehicule entity = new Vehicule();
        entity.setIdVehicule(dto.idVehicule());
        entity.setImmatriculation(dto.immatriculation());
        entity.setMarque(dto.marque());
        entity.setModele(dto.modele());
        entity.setCategorie(dto.categorie());
        entity.setTarifJournalier(dto.tarifJournalier());
        entity.setStatut(dto.statut());
        entity.setAgence(dto.agenceId() == null ? null : agenceService.getById(dto.agenceId()));
        entity.setEquipements(dto.equipementIds() == null ? List.of() : dto.equipementIds().stream().map(equipementService::getById).map(e -> (Equipement) e).toList());
        return entity;
    }

    @DeleteMapping("/{id}")
    @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }
}
