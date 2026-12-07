package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import java.math.BigDecimal;
import java.util.List;

public record VehiculeDto(Long idVehicule, String immatriculation, String marque, String modele, CategorieVehicule categorie, BigDecimal tarifJournalier, StatutVehicule statut, Long agenceId, List<Long> equipementIds) {
    public static VehiculeDto from(Vehicule entity) {
        return new VehiculeDto(entity.getIdVehicule(), entity.getImmatriculation(), entity.getMarque(), entity.getModele(), entity.getCategorie(), entity.getTarifJournalier(), entity.getStatut(), entity.getAgence() == null ? null : entity.getAgence().getIdagence(), entity.getEquipements().stream().map(e -> e.getIdEquipement()).toList());
    }
}
