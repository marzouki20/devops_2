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
import tn.esprit.autoloc.Service.IReservationService;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.Service.IClientService;
import tn.esprit.autoloc.web.dto.ReservationDto;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final IReservationService reservationService;
    private final IVehiculeService vehiculeService;
    private final IClientService clientService;

    public ReservationController(IReservationService reservationService, IVehiculeService vehiculeService, IClientService clientService) {
        this.reservationService = reservationService;
        this.vehiculeService = vehiculeService;
        this.clientService = clientService;
    }

    @PostMapping("/add")
    public ReservationDto add(@RequestBody ReservationDto reservation) {
        return ReservationDto.from(reservationService.add(toEntity(reservation)));
    }

    @GetMapping
    public List<ReservationDto> getAll() {
        return reservationService.getAll().stream().map(ReservationDto::from).toList();
    }

    @GetMapping("/{id}")
    public ReservationDto getById(@PathVariable Long id) {
        return ReservationDto.from(reservationService.getById(id));
    }

    @PutMapping("/{id}")
    public ReservationDto update(@PathVariable Long id, @RequestBody ReservationDto reservation) {
        return ReservationDto.from(reservationService.update(id, toEntity(reservation)));
    }

    private Reservation toEntity(ReservationDto dto) {
        Reservation entity = new Reservation();
        entity.setIdReservation(dto.idReservation());
        entity.setDateDebut(dto.dateDebut());
        entity.setDateFin(dto.dateFin());
        entity.setStatut(dto.statut());
        entity.setVehicule(vehiculeService.getById(dto.vehiculeId()));
        entity.setClient(clientService.getById(dto.clientId()));
        return entity;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }
}
