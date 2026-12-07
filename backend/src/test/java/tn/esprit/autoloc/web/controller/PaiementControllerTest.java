package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.IPaiementService;
import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class PaiementControllerTest {
    private final IPaiementService service = mock(IPaiementService.class);
    private final PaiementController controller = new PaiementController(service);

    @Test
    void addDelegatesInputAndReturnsSavedPaiement() {
        Paiement input = new Paiement();
        Paiement saved = new Paiement();
        when(service.add(input)).thenReturn(saved);

        assertSame(saved, controller.add(input));
        verify(service).add(input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void getAllReturnsServiceResults() {
        List<Paiement> expected = List.of(new Paiement());
        when(service.getAll()).thenReturn(expected);

        assertSame(expected, controller.getAll());
        verify(service).getAll();
        verifyNoMoreInteractions(service);
    }

    @Test
    void getByIdDelegatesIdAndReturnsServiceResult() {
        Long id = 1L;
        Paiement expected = new Paiement();
        when(service.getById(id)).thenReturn(expected);

        assertSame(expected, controller.getById(id));
        verify(service).getById(id);
        verifyNoMoreInteractions(service);
    }

    @Test
    void updateDelegatesIdAndInputAndReturnsServiceResult() {
        Long id = 1L;
        Paiement input = new Paiement();
        Paiement updated = new Paiement();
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
