package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Equipement;

public record EquipementDto(Long idEquipement, String libelle) {
    public static EquipementDto from(Equipement entity) {
        return new EquipementDto(entity.getIdEquipement(), entity.getLibelle());
    }

    public Equipement toEntity() {
        Equipement entity = new Equipement();
        entity.setIdEquipement(idEquipement);
        entity.setLibelle(libelle);
        return entity;
    }
}
