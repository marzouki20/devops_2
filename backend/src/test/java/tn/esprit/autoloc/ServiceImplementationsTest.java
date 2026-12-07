package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Repository.*;
import tn.esprit.autoloc.Service.impls.*;
import tn.esprit.autoloc.domain.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ServiceImplementationsTest {
    @Test
    void agenceServiceCoversCrudAndMissingAgency() {
        IAgenceRepository repository = mock(IAgenceRepository.class);
        AgenceServiceImpl service = new AgenceServiceImpl(repository);
        agence existing = agency("Old");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        agence update = agency("Updated");
        assertSame(existing, service.update(1L, update));
        assertEquals("Updated", existing.getNom());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.findById(99L));
    }

    @Test
    void clientServiceCoversCrudAndMissingClient() {
        IClientRepository repository = mock(IClientRepository.class);
        ClientServiceImpl service = new ClientServiceImpl(repository);
        Client existing = client("Old");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Client update = client("Updated");
        service.update(1L, update);
        assertAll(() -> assertEquals("Updated", existing.getNom()),
                () -> assertEquals("Updated", existing.getPrenom()),
                () -> assertEquals("Updated@example.com", existing.getEmail()),
                () -> assertEquals("Updated", existing.getTelephone()),
                () -> assertEquals("Updated", existing.getNumPermis()));
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void contratServiceCoversCrudAndMissingContract() {
        IContratRepository repository = mock(IContratRepository.class);
        ContratServiceImpl service = new ContratServiceImpl(repository);
        Contrat existing = contract();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Contrat update = contract();
        update.setValide(false);
        update.setMontantTotal(new BigDecimal("75.00"));
        service.update(1L, update);
        assertFalse(existing.isValide());
        assertEquals(new BigDecimal("75.00"), existing.getMontantTotal());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void employeServiceCoversCrudAndMissingEmployee() {
        IEmployeRepository repository = mock(IEmployeRepository.class);
        EmployeServiceImpl service = new EmployeServiceImpl(repository);
        Employe existing = new Employe();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        agence assigned = agency("Central");
        Employe update = new Employe();
        update.setRole(RoleEmploye.MANAGER);
        update.setAgence(assigned);
        service.update(1L, update);
        assertEquals(RoleEmploye.MANAGER, existing.getRole());
        assertSame(assigned, existing.getAgence());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void equipementServiceCoversCrudAndMissingEquipment() {
        IEquipementRepository repository = mock(IEquipementRepository.class);
        EquipementServiceImpl service = new EquipementServiceImpl(repository);
        Equipement existing = new Equipement();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Equipement update = new Equipement();
        update.setLibelle("GPS");
        service.update(1L, update);
        assertEquals("GPS", existing.getLibelle());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void maintenanceServiceCoversCrudAndMissingMaintenance() {
        IMaintenanceRepository repository = mock(IMaintenanceRepository.class);
        MaintenanceServiceImpl service = new MaintenanceServiceImpl(repository);
        Maintenance existing = new Maintenance();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Maintenance update = new Maintenance();
        update.setDescription("Oil change");
        update.setDateDebut(LocalDate.parse("2026-01-02"));
        service.update(1L, update);
        assertEquals("Oil change", existing.getDescription());
        assertEquals(LocalDate.parse("2026-01-02"), existing.getDateDebut());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void paiementServiceCoversCrudAndMissingPayment() {
        IPaiementRepository repository = mock(IPaiementRepository.class);
        PaiementServiceImpl service = new PaiementServiceImpl(repository);
        Paiement existing = new Paiement();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Paiement update = new Paiement();
        update.setMontant(new BigDecimal("25.00"));
        update.setDatePaiement(LocalDate.parse("2026-01-02"));
        update.setModePaiement(ModePaiement.CARTE);
        service.update(1L, update);
        assertEquals(new BigDecimal("25.00"), existing.getMontant());
        assertEquals(ModePaiement.CARTE, existing.getModePaiement());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void reservationServiceCoversCrudAndMissingReservation() {
        IReservationRepository repository = mock(IReservationRepository.class);
        ReservationServiceImpl service = new ReservationServiceImpl(repository);
        Reservation existing = new Reservation();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Reservation update = new Reservation();
        update.setStatut(StatutReservation.CONFIRMEE);
        update.setDateDebut(LocalDate.parse("2026-02-01"));
        service.update(1L, update);
        assertEquals(StatutReservation.CONFIRMEE, existing.getStatut());
        assertEquals(LocalDate.parse("2026-02-01"), existing.getDateDebut());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    @Test
    void vehiculeServiceCoversCrudAndMissingVehicle() {
        IVehiculeRepository repository = mock(IVehiculeRepository.class);
        VehiculeServiceImpl service = new VehiculeServiceImpl(repository);
        Vehicule existing = new Vehicule();
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.findById(99L)).thenReturn(Optional.empty());
        when(repository.findAll()).thenReturn(List.of(existing));
        when(repository.save(any())).thenAnswer(call -> call.getArgument(0));

        assertSame(existing, service.findById(1L));
        assertSame(existing, service.getById(1L));
        assertEquals(List.of(existing), service.getAll());
        assertSame(existing, service.add(existing));
        Vehicule update = new Vehicule();
        update.setImmatriculation("123 TU 4567");
        update.setMarque("Toyota");
        update.setModele("Yaris");
        update.setTarifJournalier(new BigDecimal("90.00"));
        service.update(1L, update);
        assertEquals("123 TU 4567", existing.getImmatriculation());
        assertEquals("Toyota", existing.getMarque());
        assertEquals("Yaris", existing.getModele());
        assertEquals(new BigDecimal("90.00"), existing.getTarifJournalier());
        service.delete(1L);
        verify(repository).delete(existing);
        assertThrows(IllegalArgumentException.class, () -> service.getById(99L));
    }

    private static agence agency(String name) {
        agence entity = new agence();
        entity.setNom(name);
        entity.setVille(name);
        entity.setAdresse(name);
        entity.setTelephone(name);
        return entity;
    }

    private static Client client(String name) {
        Client entity = new Client();
        entity.setNom(name);
        entity.setPrenom(name);
        entity.setEmail(name + "@example.com");
        entity.setTelephone(name);
        entity.setNumPermis(name);
        entity.setDateInscription(LocalDate.parse("2026-01-01"));
        return entity;
    }

    private static Contrat contract() {
        Contrat entity = new Contrat();
        entity.setDateSignature(LocalDate.parse("2026-01-01"));
        entity.setMontantTotal(new BigDecimal("100.00"));
        entity.setValide(true);
        return entity;
    }
}
