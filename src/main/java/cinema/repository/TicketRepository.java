package cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cinema.model.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    long countByScreeningId(Long screeningId);
}