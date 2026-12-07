package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import java.time.LocalDate;

public record ReservationDto(Long idReservation, LocalDate dateDebut, LocalDate dateFin, StatutReservation statut, Long vehiculeId, Long clientId) {
    public static ReservationDto from(Reservation entity) {
        return new ReservationDto(entity.getIdReservation(), entity.getDateDebut(), entity.getDateFin(), entity.getStatut(), entity.getVehicule() == null ? null : entity.getVehicule().getIdVehicule(), entity.getClient() == null ? null : entity.getClient().getIdClient());
    }
}
