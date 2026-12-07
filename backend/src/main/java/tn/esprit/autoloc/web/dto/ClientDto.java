package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Client;
import java.time.LocalDate;

public record ClientDto(Long idClient, String nom, String prenom, String email, String telephone, String numPermis, LocalDate dateInscription) {
    public static ClientDto from(Client entity) {
        return new ClientDto(entity.getIdClient(), entity.getNom(), entity.getPrenom(), entity.getEmail(), entity.getTelephone(), entity.getNumPermis(), entity.getDateInscription());
    }

    public Client toEntity() {
        Client entity = new Client();
        entity.setIdClient(idClient);
        entity.setNom(nom);
        entity.setPrenom(prenom);
        entity.setEmail(email);
        entity.setTelephone(telephone);
        entity.setNumPermis(numPermis);
        entity.setDateInscription(dateInscription);
        return entity;
    }
}
