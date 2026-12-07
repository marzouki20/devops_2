package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.IEquipementService;
import tn.esprit.autoloc.domain.Equipement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class EquipementControllerTest {
    private final IEquipementService service = mock(IEquipementService.class);
    private final EquipementController controller = new EquipementController(service);

    @Test
    void addDelegatesInputAndReturnsSavedEquipement() {
        Equipement input = new Equipement();
        Equipement saved = new Equipement();
        when(service.add(input)).thenReturn(saved);

        assertSame(saved, controller.add(input));
        verify(service).add(input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void getAllReturnsServiceResults() {
        List<Equipement> expected = List.of(new Equipement());
        when(service.getAll()).thenReturn(expected);

        assertSame(expected, controller.getAll());
        verify(service).getAll();
        verifyNoMoreInteractions(service);
    }

    @Test
    void getByIdDelegatesIdAndReturnsServiceResult() {
        Long id = 1L;
        Equipement expected = new Equipement();
        when(service.getById(id)).thenReturn(expected);

        assertSame(expected, controller.getById(id));
        verify(service).getById(id);
        verifyNoMoreInteractions(service);
    }

    @Test
    void updateDelegatesIdAndInputAndReturnsServiceResult() {
        Long id = 1L;
        Equipement input = new Equipement();
        Equipement updated = new Equipement();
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
