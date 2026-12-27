package fp.paloma.tickets.controller;

import fp.paloma.tickets.model.Estado;
import fp.paloma.tickets.model.Ticket;
import fp.paloma.tickets.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

    @GetMapping("/{id}")
    public Ticket buscar(@PathVariable Long id) {
        return ticketService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void borrar(@PathVariable Long id) {
        ticketService.borrar(id);
    }

    @PutMapping("/{id}")
    public Ticket editar(@PathVariable Long id, @RequestBody @Valid Ticket datos) {
        return ticketService.editar(id, datos);
    }

    public List<Ticket> listar(@RequestParam(required = false) Estado estado) {
        return ticketService.listar(estado);
    }
}
