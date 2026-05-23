package cinema.service;

import org.springframework.stereotype.Service;
import cinema.model.entity.*;
import cinema.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final ScreeningRepository screeningRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository,
                         ScreeningRepository screeningRepository,
                         UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.screeningRepository = screeningRepository;
        this.userRepository = userRepository;
    }

    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }

    public Ticket findById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Билет не найден"));
    }

    public Ticket buyTicket(Long screeningId, Long userId) {

        Screening screening = screeningRepository.findById(screeningId)
                .orElseThrow(() -> new RuntimeException("Сеанс не найден"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        long soldTickets = ticketRepository.countByScreeningId(screeningId);
        if (soldTickets >= screening.getHall().getCapacity()) {
            throw new RuntimeException("Зал переполнен");
        }

        Ticket ticket = new Ticket(
                screening,
                user,
                LocalDateTime.now()
        );

        return ticketRepository.save(ticket);
    }

    public void refundTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Билет не найден"));

        Screening screening = ticket.getScreening();

        if (screening.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Нельзя вернуть билет после начала сеанса");
        }

        ticketRepository.delete(ticket);
    }
}