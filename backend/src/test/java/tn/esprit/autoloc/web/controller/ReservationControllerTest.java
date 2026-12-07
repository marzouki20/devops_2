package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.Service.IReservationService;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class ReservationControllerTest {
    private final IReservationService service = mock(IReservationService.class);
    private final ReservationController controller = new ReservationController(service);

    @Test
    void addDelegatesInputAndReturnsSavedReservation() {
        Reservation input = new Reservation();
        Reservation saved = new Reservation();
        when(service.add(input)).thenReturn(saved);

        assertSame(saved, controller.add(input));
        verify(service).add(input);
        verifyNoMoreInteractions(service);
    }

    @Test
    void getAllReturnsServiceResults() {
        List<Reservation> expected = List.of(new Reservation());
        when(service.getAll()).thenReturn(expected);

        assertSame(expected, controller.getAll());
        verify(service).getAll();
        verifyNoMoreInteractions(service);
    }

    @Test
    void getByIdDelegatesIdAndReturnsServiceResult() {
        Long id = 1L;
        Reservation expected = new Reservation();
        when(service.getById(id)).thenReturn(expected);

        assertSame(expected, controller.getById(id));
        verify(service).getById(id);
        verifyNoMoreInteractions(service);
    }

    @Test
    void updateDelegatesIdAndInputAndReturnsServiceResult() {
        Long id = 1L;
        Reservation input = new Reservation();
        Reservation updated = new Reservation();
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
