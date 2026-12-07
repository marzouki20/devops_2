package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Contrat;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratDto(Long idContrat, LocalDate dateSignature, BigDecimal montantTotal, boolean valide, Long reservationId) {
    public static ContratDto from(Contrat entity) {
        return new ContratDto(entity.getIdContrat(), entity.getDateSignature(), entity.getMontantTotal(), entity.isValide(), entity.getReservation() == null ? null : entity.getReservation().getIdReservation());
    }
}
