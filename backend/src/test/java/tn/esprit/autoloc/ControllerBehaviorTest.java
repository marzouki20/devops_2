package tn.esprit.autoloc;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.*;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.web.controller.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ControllerBehaviorTest {
    @Test
    void agencyEndpointsDelegateToService() {
        IAgenceService service = mock(IAgenceService.class);
        AgenceController controller = new AgenceController(service);
        agence entity = new agence();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void clientEndpointsDelegateToService() {
        IClientService service = mock(IClientService.class);
        ClientController controller = new ClientController(service);
        Client entity = new Client();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void contractEndpointsDelegateToService() {
        IContratService service = mock(IContratService.class);
        ContratController controller = new ContratController(service);
        Contrat entity = new Contrat();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void employeeEndpointsDelegateToService() {
        IEmployeService service = mock(IEmployeService.class);
        EmployeController controller = new EmployeController(service);
        Employe entity = new Employe();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void equipmentEndpointsDelegateToService() {
        IEquipementService service = mock(IEquipementService.class);
        EquipementController controller = new EquipementController(service);
        Equipement entity = new Equipement();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void maintenanceEndpointsDelegateToService() {
        IMaintenanceService service = mock(IMaintenanceService.class);
        MaintenanceController controller = new MaintenanceController(service);
        Maintenance entity = new Maintenance();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void paymentEndpointsDelegateToService() {
        IPaiementService service = mock(IPaiementService.class);
        PaiementController controller = new PaiementController(service);
        Paiement entity = new Paiement();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void reservationEndpointsDelegateToService() {
        IReservationService service = mock(IReservationService.class);
        ReservationController controller = new ReservationController(service);
        Reservation entity = new Reservation();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }

    @Test
    void vehicleEndpointsDelegateToService() {
        IVehiculeService service = mock(IVehiculeService.class);
        VehiculeController controller = new VehiculeController(service);
        Vehicule entity = new Vehicule();
        when(service.add(any())).thenReturn(entity);
        when(service.getAll()).thenReturn(List.of(entity));
        when(service.getById(1L)).thenReturn(entity);
        when(service.update(1L, entity)).thenReturn(entity);
        assertAll(() -> assertSame(entity, controller.add(entity)),
                () -> assertEquals(List.of(entity), controller.getAll()),
                () -> assertSame(entity, controller.getById(1L)),
                () -> assertSame(entity, controller.update(1L, entity)));
        controller.delete(1L);
        verify(service).delete(1L);
    }
}
