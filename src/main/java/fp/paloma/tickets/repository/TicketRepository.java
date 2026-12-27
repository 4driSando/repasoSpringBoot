package fp.paloma.tickets.repository;

import fp.paloma.tickets.model.Estado;
import fp.paloma.tickets.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByEstado(Estado estado);
}
