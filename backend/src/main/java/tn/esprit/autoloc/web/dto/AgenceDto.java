package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.agence;

public record AgenceDto(Long idagence, String nom, String ville, String adresse, String telephone) {
    public static AgenceDto from(agence entity) {
        return new AgenceDto(entity.getIdagence(), entity.getNom(), entity.getVille(), entity.getAdresse(), entity.getTelephone());
    }

    public agence toEntity() {
        agence entity = new agence();
        entity.setIdagence(idagence);
        entity.setNom(nom);
        entity.setVille(ville);
        entity.setAdresse(adresse);
        entity.setTelephone(telephone);
        return entity;
    }
}
