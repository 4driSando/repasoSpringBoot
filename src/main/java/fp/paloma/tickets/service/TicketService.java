package fp.paloma.tickets.service;

import fp.paloma.tickets.model.Estado;
import fp.paloma.tickets.model.Ticket;
import fp.paloma.tickets.repository.TicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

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

    public Ticket buscar(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    public Ticket editar(Long id, Ticket datos) {
        Ticket ticket = buscar(id);
        ticket.setTitulo(datos.getTitulo());
        ticket.setDescripcion(datos.getDescripcion());
        ticket.setEstado(datos.getEstado());
        return repository.save(ticket);
    }

    public List<Ticket> listar(Estado estado) {
        List<Ticket> lista;
        if (estado == null){
            lista = repository.findAll();
        } else {
            lista = repository.findbyEstado(estado);
        }

        return lista;
    }

}