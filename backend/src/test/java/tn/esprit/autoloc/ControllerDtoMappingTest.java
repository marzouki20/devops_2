package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.*;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.web.controller.*;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllerDtoMappingTest {
    @Test
    void agencyControllerUsesDtoForEveryRoute() {
        IAgenceService service = mock(IAgenceService.class);
        AgenceController controller = new AgenceController(service);
        AgenceDto input = new AgenceDto(null, "Centre", "Tunis", "Avenue", "71123456");
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenReturn(input.toEntity());
        when(service.getAll()).thenReturn(List.of(input.toEntity()));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals("Centre", controller.add(input).nom());
        assertEquals(1, controller.getAll().size());
        assertEquals("Tunis", controller.getById(1L).ville());
        assertEquals("Centre", controller.update(1L, input).nom());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void clientControllerUsesDtoForEveryRoute() {
        IClientService service = mock(IClientService.class);
        ClientController controller = new ClientController(service);
        ClientDto input = new ClientDto(null, "Ben Ali", "Amina", "amina@example.com", "22111222", "TN-123", LocalDate.parse("2026-01-01"));
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> input.toEntity());
        when(service.getAll()).thenReturn(List.of(input.toEntity()));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals("amina@example.com", controller.add(input).email());
        assertEquals(1, controller.getAll().size());
        assertEquals("Ben Ali", controller.getById(1L).nom());
        assertEquals("Amina", controller.update(1L, input).prenom());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void equipmentControllerUsesDtoForEveryRoute() {
        IEquipementService service = mock(IEquipementService.class);
        EquipementController controller = new EquipementController(service);
        EquipementDto input = new EquipementDto(null, "GPS");
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenReturn(input.toEntity());
        when(service.getAll()).thenReturn(List.of(input.toEntity()));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals("GPS", controller.add(input).libelle());
        assertEquals(1, controller.getAll().size());
        assertEquals("GPS", controller.getById(1L).libelle());
        assertEquals("GPS", controller.update(1L, input).libelle());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void employeeControllerResolvesAgencyId() {
        IEmployeService service = mock(IEmployeService.class);
        IAgenceService agencies = mock(IAgenceService.class);
        EmployeController controller = new EmployeController(service, agencies);
        agence agency = agency(8L);
        EmployeDto input = new EmployeDto(null, RoleEmploye.AGENT, 8L);
        when(agencies.getById(8L)).thenReturn(agency);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> employee(agency));
        when(service.getAll()).thenReturn(List.of(employee(agency)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(8L, controller.add(input).agenceId());
        assertEquals(8L, controller.getAll().get(0).agenceId());
        assertEquals(8L, controller.getById(1L).agenceId());
        assertEquals(8L, controller.update(1L, input).agenceId());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void contractControllerResolvesReservationId() {
        IContratService service = mock(IContratService.class);
        IReservationService reservations = mock(IReservationService.class);
        ContratController controller = new ContratController(service, reservations);
        Reservation reservation = reservation(3L);
        ContratDto input = new ContratDto(null, LocalDate.parse("2026-02-01"), new BigDecimal("300.00"), true, 3L);
        when(reservations.getById(3L)).thenReturn(reservation);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> contract(reservation));
        when(service.getAll()).thenReturn(List.of(contract(reservation)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(3L, controller.add(input).reservationId());
        assertEquals(3L, controller.getAll().get(0).reservationId());
        assertEquals(3L, controller.getById(1L).reservationId());
        assertEquals(3L, controller.update(1L, input).reservationId());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void maintenanceControllerResolvesVehicleId() {
        IMaintenanceService service = mock(IMaintenanceService.class);
        IVehiculeService vehicles = mock(IVehiculeService.class);
        MaintenanceController controller = new MaintenanceController(service, vehicles);
        Vehicule vehicle = vehicle(5L);
        MaintenanceDto input = new MaintenanceDto(null, LocalDate.parse("2026-03-01"), LocalDate.parse("2026-03-02"), "Inspection", 5L);
        when(vehicles.getById(5L)).thenReturn(vehicle);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> maintenance(vehicle));
        when(service.getAll()).thenReturn(List.of(maintenance(vehicle)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(5L, controller.add(input).vehiculeId());
        assertEquals(5L, controller.getAll().get(0).vehiculeId());
        assertEquals(5L, controller.getById(1L).vehiculeId());
        assertEquals(5L, controller.update(1L, input).vehiculeId());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void paymentControllerResolvesContractId() {
        IPaiementService service = mock(IPaiementService.class);
        IContratService contracts = mock(IContratService.class);
        PaiementController controller = new PaiementController(service, contracts);
        Contrat contract = contract(reservation(4L));
        contract.setIdContrat(6L);
        PaiementDto input = new PaiementDto(null, new BigDecimal("125.00"), LocalDate.parse("2026-03-01"), ModePaiement.CARTE, 6L);
        when(contracts.getById(6L)).thenReturn(contract);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> payment(contract));
        when(service.getAll()).thenReturn(List.of(payment(contract)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(6L, controller.add(input).contratId());
        assertEquals(6L, controller.getAll().get(0).contratId());
        assertEquals(6L, controller.getById(1L).contratId());
        assertEquals(6L, controller.update(1L, input).contratId());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void reservationControllerResolvesVehicleAndClientIds() {
        IReservationService service = mock(IReservationService.class);
        IVehiculeService vehicles = mock(IVehiculeService.class);
        IClientService clients = mock(IClientService.class);
        ReservationController controller = new ReservationController(service, vehicles, clients);
        Vehicule vehicle = vehicle(5L);
        Client client = client(7L);
        ReservationDto input = new ReservationDto(null, LocalDate.parse("2026-03-01"), LocalDate.parse("2026-03-04"), StatutReservation.CONFIRMEE, 5L, 7L);
        when(vehicles.getById(5L)).thenReturn(vehicle);
        when(clients.getById(7L)).thenReturn(client);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> reservation(vehicle, client));
        when(service.getAll()).thenReturn(List.of(reservation(vehicle, client)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(7L, controller.add(input).clientId());
        assertEquals(5L, controller.getAll().get(0).vehiculeId());
        assertEquals(7L, controller.getById(1L).clientId());
        assertEquals(5L, controller.update(1L, input).vehiculeId());
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void vehicleControllerResolvesAgencyAndEquipmentIds() {
        IVehiculeService service = mock(IVehiculeService.class);
        IAgenceService agencies = mock(IAgenceService.class);
        IEquipementService equipmentService = mock(IEquipementService.class);
        VehiculeController controller = new VehiculeController(service, agencies, equipmentService);
        agence agency = agency(8L);
        Equipement equipment = new Equipement();
        equipment.setIdEquipement(12L);
        VehiculeDto input = new VehiculeDto(null, "123 TU 4567", "Toyota", "Yaris", CategorieVehicule.CITADINE,
                new BigDecimal("90.00"), StatutVehicule.DISPONIBLE, 8L, List.of(12L));
        when(agencies.getById(8L)).thenReturn(agency);
        when(equipmentService.getById(12L)).thenReturn(equipment);
        when(service.add(any())).thenAnswer(call -> call.getArgument(0));
        when(service.getById(1L)).thenAnswer(call -> vehicle(agency, equipment));
        when(service.getAll()).thenReturn(List.of(vehicle(agency, equipment)));
        when(service.update(eq(1L), any())).thenAnswer(call -> call.getArgument(1));

        assertEquals(List.of(12L), controller.add(input).equipementIds());
        assertEquals(8L, controller.getAll().get(0).agenceId());
        assertEquals(List.of(12L), controller.getById(1L).equipementIds());
        assertEquals(8L, controller.update(1L, input).agenceId());
        controller.delete(1L);
        verify(service).delete(1L);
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

    private static Vehicule vehicle(agence agency, Equipement equipment) {
        Vehicule entity = vehicle(5L);
        entity.setAgence(agency);
        entity.setEquipements(List.of(equipment));
        return entity;
    }

    private static Employe employee(agence agency) {
        Employe entity = new Employe();
        entity.setAgence(agency);
        return entity;
    }

    private static Reservation reservation(Long id) {
        Reservation entity = new Reservation();
        entity.setIdReservation(id);
        return entity;
    }

    private static Reservation reservation(Vehicule vehicle, Client client) {
        Reservation entity = reservation(3L);
        entity.setVehicule(vehicle);
        entity.setClient(client);
        return entity;
    }

    private static Contrat contract(Reservation reservation) {
        Contrat entity = new Contrat();
        entity.setIdContrat(6L);
        entity.setReservation(reservation);
        return entity;
    }

    private static Maintenance maintenance(Vehicule vehicle) {
        Maintenance entity = new Maintenance();
        entity.setVehicule(vehicle);
        return entity;
    }

    private static Paiement payment(Contrat contract) {
        Paiement entity = new Paiement();
        entity.setContrat(contract);
        return entity;
    }
}
