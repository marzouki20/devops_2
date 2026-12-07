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
import tn.esprit.autoloc.Service.IContratService;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.Service.IReservationService;
import tn.esprit.autoloc.web.dto.ContratDto;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {

    private final IContratService contratService;
    private final IReservationService reservationService;

    public ContratController(IContratService contratService, IReservationService reservationService) {
        this.contratService = contratService;
        this.reservationService = reservationService;
    }

    @PostMapping("/add")
    public ContratDto add(@RequestBody ContratDto contrat) {
        return ContratDto.from(contratService.add(toEntity(contrat)));
    }

    @GetMapping
    public List<ContratDto> getAll() {
        return contratService.getAll().stream().map(ContratDto::from).toList();
    }

    @GetMapping("/{id}")
    public ContratDto getById(@PathVariable Long id) {
        return ContratDto.from(contratService.getById(id));
    }

    @PutMapping("/{id}")
    public ContratDto update(@PathVariable Long id, @RequestBody ContratDto contrat) {
        return ContratDto.from(contratService.update(id, toEntity(contrat)));
    }

    private Contrat toEntity(ContratDto dto) {
        Contrat entity = new Contrat();
        entity.setIdContrat(dto.idContrat());
        entity.setDateSignature(dto.dateSignature());
        entity.setMontantTotal(dto.montantTotal());
        entity.setValide(dto.valide());
        entity.setReservation(reservationService.getById(dto.reservationId()));
        return entity;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        contratService.delete(id);
    }
}
