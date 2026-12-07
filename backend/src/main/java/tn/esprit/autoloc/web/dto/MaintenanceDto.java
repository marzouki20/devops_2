package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Maintenance;
import java.time.LocalDate;

public record MaintenanceDto(Long idMaintenance, LocalDate dateDebut, LocalDate dateFin, String description, Long vehiculeId) {
    public static MaintenanceDto from(Maintenance entity) {
        return new MaintenanceDto(entity.getIdMaintenance(), entity.getDateDebut(), entity.getDateFin(), entity.getDescription(), entity.getVehicule() == null ? null : entity.getVehicule().getIdVehicule());
    }
}
