package cinema.controller;

import org.springframework.web.bind.annotation.*;
import cinema.model.entity.Ticket;
import cinema.service.TicketService;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping
    public List<Ticket> getAll() {
        return ticketService.findAll();
    }

    @GetMapping("/{id}")
    public Ticket getById(@PathVariable Long id) {
        return ticketService.findById(id);
    }

    @PostMapping("/buy")
    public Ticket buyTicket(@RequestParam Long screeningId,
                            @RequestParam Long userId) {
        return ticketService.buyTicket(screeningId, userId);
    }

    @DeleteMapping("/refund/{ticketId}")
    public void refundTicket(@PathVariable Long ticketId) {
        ticketService.refundTicket(ticketId);
    }
}