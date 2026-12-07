package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.IVehiculeService;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class VehiculeControllerTest {
    private final IVehiculeService service = mock(IVehiculeService.class);
    private final VehiculeController controller = new VehiculeController(service);

    @Test
    void addDelegatesInputAndReturnsSavedVehicule() {
        Vehicule input = new Vehicule();
        Vehicule saved = new Vehicule();
        when(service.add(input)).thenReturn(saved);

        assertSame(saved, controller.add(input));
        verify(service).add(input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void getAllReturnsServiceResults() {
        List<Vehicule> expected = List.of(new Vehicule());
        when(service.getAll()).thenReturn(expected);

        assertSame(expected, controller.getAll());
        verify(service).getAll();
        verifyNoMoreInteractions(service);
    }

    @Test
    void getByIdDelegatesIdAndReturnsServiceResult() {
        Long id = 1L;
        Vehicule expected = new Vehicule();
        when(service.getById(id)).thenReturn(expected);

        assertSame(expected, controller.getById(id));
        verify(service).getById(id);
        verifyNoMoreInteractions(service);
    }

    @Test
    void updateDelegatesIdAndInputAndReturnsServiceResult() {
        Long id = 1L;
        Vehicule input = new Vehicule();
        Vehicule updated = new Vehicule();
        when(service.update(id, input)).thenReturn(updated);

        assertSame(updated, controller.update(id, input));
        verify(service).update(id, input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void deleteDelegatesId() {
        Long id = 1L;

        controller.delete(id);

        verify(service).delete(id);
        verifyNoMoreInteractions(service);
    }
}
