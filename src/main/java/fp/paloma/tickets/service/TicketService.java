package fp.paloma.tickets.service;

import fp.paloma.tickets.model.Ticket;
import fp.paloma.tickets.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repository;

    public TicketService(TicketRepository repository) {
        this.repository = repository;
    }

    public List<Ticket> listar() {
        return repository.findAll();
    }

    public Ticket crear(Ticket ticket) {
        return repository.save(ticket);
    }
}