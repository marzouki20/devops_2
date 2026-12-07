package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.RoleEmploye;

public record EmployeDto(Long idEmploye, RoleEmploye role, Long agenceId) {
    public static EmployeDto from(Employe entity) {
        return new EmployeDto(entity.getIdEmploye(), entity.getRole(), entity.getAgence() == null ? null : entity.getAgence().getIdagence());
    }
}
