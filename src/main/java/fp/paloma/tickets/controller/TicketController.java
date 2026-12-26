package fp.paloma.tickets.controller;

import fp.paloma.tickets.model.Ticket;
import fp.paloma.tickets.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> listar() {
        return ticketService.listar();
    }

    @PostMapping
    public Ticket crear(@RequestBody @Valid Ticket ticket) {
        return ticketService.crear(ticket);
    }
}
