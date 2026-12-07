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
import tn.esprit.autoloc.Service.IPaiementService;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.Service.IContratService;
import tn.esprit.autoloc.web.dto.PaiementDto;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final IPaiementService paiementService;
    private final IContratService contratService;

    public PaiementController(IPaiementService paiementService, IContratService contratService) {
        this.paiementService = paiementService;
        this.contratService = contratService;
    }

    @PostMapping("/add")
    public PaiementDto add(@RequestBody PaiementDto paiement) {
        return PaiementDto.from(paiementService.add(toEntity(paiement)));
    }

    @GetMapping
    public List<PaiementDto> getAll() {
        return paiementService.getAll().stream().map(PaiementDto::from).toList();
    }

    @GetMapping("/{id}")
    public PaiementDto getById(@PathVariable Long id) {
        return PaiementDto.from(paiementService.getById(id));
    }

    @PutMapping("/{id}")
    public PaiementDto update(@PathVariable Long id, @RequestBody PaiementDto paiement) {
        return PaiementDto.from(paiementService.update(id, toEntity(paiement)));
    }

    private Paiement toEntity(PaiementDto dto) {
        Paiement entity = new Paiement();
        entity.setIdPaiement(dto.idPaiement());
        entity.setMontant(dto.montant());
        entity.setDatePaiement(dto.datePaiement());
        entity.setModePaiement(dto.modePaiement());
        entity.setContrat(contratService.getById(dto.contratId()));
        return entity;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        paiementService.delete(id);
    }
}
