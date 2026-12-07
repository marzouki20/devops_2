package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.ModePaiement;
import tn.esprit.autoloc.domain.Paiement;
import java.math.BigDecimal;
import java.time.LocalDate;

public record PaiementDto(Long idPaiement, BigDecimal montant, LocalDate datePaiement, ModePaiement modePaiement, Long contratId) {
    public static PaiementDto from(Paiement entity) {
        return new PaiementDto(entity.getIdPaiement(), entity.getMontant(), entity.getDatePaiement(), entity.getModePaiement(), entity.getContrat() == null ? null : entity.getContrat().getIdContrat());
    }
}
