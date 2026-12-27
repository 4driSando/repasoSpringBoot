package fp.paloma.tickets;

import fp.paloma.tickets.model.Ticket;
import fp.paloma.tickets.repository.TicketRepository;
import fp.paloma.tickets.service.TicketService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {

    @Mock
    private TicketRepository repository;

    @InjectMocks
    private TicketService service;

    @Test
    void buscarDevuelve404SiNoExiste() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> service.buscar(99L));
    }

    @Test
    void crearGuardaElTicket() {

        Ticket ticket = new Ticket();
        ticket.setTitulo("No va la impresora");
        when(repository.save(ticket)).thenReturn(ticket);

        Ticket resultado = service.crear(ticket);
        assertEquals(ticket, resultado);
    }
}