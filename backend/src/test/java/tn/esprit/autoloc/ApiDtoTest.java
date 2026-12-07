package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ApiDtoTest {
    @Test
    void agencyAndClientDtosRoundTripScalarFields() {
        agence agency = new agence();
        agency.setIdagence(1L);
        agency.setNom("Centre");
        agency.setVille("Tunis");
        agency.setAdresse("10 Avenue Habib Bourguiba");
        agency.setTelephone("71123456");
        AgenceDto agencyDto = AgenceDto.from(agency);
        assertEquals(agency.getNom(), agencyDto.toEntity().getNom());
        assertEquals(agency.getIdagence(), agencyDto.toEntity().getIdagence());

        Client client = new Client();
        client.setIdClient(2L);
        client.setNom("Khalil");
        client.setPrenom("Mohamed");
        client.setEmail("khalil@example.com");
        client.setTelephone("22111222");
        client.setNumPermis("TN-12345");
        client.setDateInscription(LocalDate.parse("2026-01-01"));
        ClientDto clientDto = ClientDto.from(client);
        Client copy = clientDto.toEntity();
        assertAll(() -> assertEquals(client.getIdClient(), copy.getIdClient()),
                () -> assertEquals(client.getEmail(), copy.getEmail()),
                () -> assertEquals(client.getDateInscription(), copy.getDateInscription()));
    }

    @Test
    void relationDtosExposeOnlyRelatedIds() {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(4L);
        reservation.setVehicule(vehicle(5L));
        reservation.setClient(client(6L));
        ReservationDto reservationDto = ReservationDto.from(reservation);
        assertEquals(5L, reservationDto.vehiculeId());
        assertEquals(6L, reservationDto.clientId());

        Contrat contract = new Contrat();
        contract.setIdContrat(7L);
        contract.setReservation(reservation);
        assertEquals(4L, ContratDto.from(contract).reservationId());

        Paiement payment = new Paiement();
        payment.setContrat(contract);
        assertEquals(7L, PaiementDto.from(payment).contratId());

        Maintenance maintenance = new Maintenance();
        maintenance.setVehicule(vehicle(5L));
        assertEquals(5L, MaintenanceDto.from(maintenance).vehiculeId());

        Employe employee = new Employe();
        employee.setAgence(agency(8L));
        assertEquals(8L, EmployeDto.from(employee).agenceId());
    }

    @Test
    void vehicleAndEquipmentDtosDoNotExposeEntityCollections() {
        Equipement equipment = new Equipement();
        equipment.setIdEquipement(12L);
        equipment.setLibelle("GPS");
        EquipementDto equipmentDto = EquipementDto.from(equipment);
        assertEquals("GPS", equipmentDto.toEntity().getLibelle());

        Vehicule vehicle = vehicle(9L);
        vehicle.setAgence(agency(8L));
        vehicle.setEquipements(List.of(equipment));
        VehiculeDto vehicleDto = VehiculeDto.from(vehicle);
        assertEquals(8L, vehicleDto.agenceId());
        assertEquals(List.of(12L), vehicleDto.equipementIds());
        assertNull(EmployeDto.from(new Employe()).agenceId());
    }

    private static agence agency(Long id) {
        agence entity = new agence();
        entity.setIdagence(id);
        return entity;
    }

    private static Client client(Long id) {
        Client entity = new Client();
        entity.setIdClient(id);
        return entity;
    }

    private static Vehicule vehicle(Long id) {
        Vehicule entity = new Vehicule();
        entity.setIdVehicule(id);
        return entity;
    }
}
