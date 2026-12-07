package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.IAgenceService;
import tn.esprit.autoloc.domain.agence;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class AgenceControllerTest {
    private final IAgenceService service = mock(IAgenceService.class);
    private final AgenceController controller = new AgenceController(service);

    @Test
    void addDelegatesInputAndReturnsSavedAgence() {
        agence input = new agence();
        agence saved = new agence();
        when(service.add(input)).thenReturn(saved);

        assertSame(saved, controller.add(input));
        verify(service).add(input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void getAllReturnsServiceResults() {
        List<agence> expected = List.of(new agence());
        when(service.getAll()).thenReturn(expected);

        assertSame(expected, controller.getAll());
        verify(service).getAll();
        verifyNoMoreInteractions(service);
    }

    @Test
    void getByIdDelegatesIdAndReturnsServiceResult() {
        Long id = 1L;
        agence expected = new agence();
        when(service.getById(id)).thenReturn(expected);

        assertSame(expected, controller.getById(id));
        verify(service).getById(id);
        verifyNoMoreInteractions(service);
    }

    @Test
    void updateDelegatesIdAndInputAndReturnsServiceResult() {
        Long id = 1L;
        agence input = new agence();
        agence updated = new agence();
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
