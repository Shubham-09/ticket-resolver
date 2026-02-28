package com.demo.ticketresolver.controller;

import com.demo.ticketresolver.exception.InvalidTicketStateException;
import com.demo.ticketresolver.model.Ticket;
import com.demo.ticketresolver.model.TicketStatus;
import com.demo.ticketresolver.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// TODO: Mark this class as a REST Controller
@RestController
// TODO: Set the base routing path for all endpoints in this controller to "/api"
@RequestMapping("/api")
public class TicketController {

    // TODO: Inject the TicketRepository via the constructor
//    @Autowired
    private final TicketRepository ticketRepository;

    public TicketController(@Autowired TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    // TODO: Map this method to handle HTTP GET requests
    // Endpoint: GET /api
    @GetMapping()
    public List<Ticket> getAllTickets() {
        // TODO: Use the TicketRepository to fetch all tickets from the database
        return ticketRepository.findAllByOrderByCreatedAtDesc();
    }

    // TODO: Map this method to handle HTTP GET requests for the "/open" path
    // Endpoint: GET /api/open
    @GetMapping("/open")
    public List<Ticket> getOpenTickets() {
        return ticketRepository.findByStatusOrderByCreatedAtDesc(TicketStatus.OPEN);
    }

    // TODO: Map this method to handle HTTP POST requests
    // Endpoint: POST /api
    @PostMapping()
    // TODO: Tell Spring to extract the 'ticket' object from the incoming JSON request body
    public Ticket createTicket(@RequestBody Ticket ticket) {
        // TODO: Use the TicketRepository to save the new ticket to the database
        return ticketRepository.save(ticket);
    }

    // TODO: Map this method to handle HTTP POST requests to resolve a specific ticket by ID
    // Endpoint: POST /api/{id}/resolve
    @PostMapping("/{id}/resolve")
    // TODO: Tell Spring to extract the 'id' variable directly from the URL path
    public ResponseEntity<Ticket> resolveTicket(@PathVariable("id") Long id) {

        // 1. Ask the repository to find the ticket by its ID
        // (It returns an Optional because the ticket might not exist!)
        Optional<Ticket> optionalTicket = ticketRepository.findById(id);
        // 2. Check if the ticket was actually found in the database
        if (optionalTicket.isPresent()) {

            // Extract the real Ticket object from the Optional wrapper
            Ticket ticket = optionalTicket.get();

            // TODO: Implement Invalid State Transition Exception check.
            // Challenge: Prevent a user from resolving a ticket that is ALREADY resolved.
            // 1. Check if the ticket's current status is RESOLVED.
            // 2. If it is, throw your custom InvalidTicketStateException with a descriptive message.
            if (ticket.getStatus().equals(TicketStatus.RESOLVED)) {
                throw new InvalidTicketStateException(
                        "Ticket is already resolved and cannot be closed again."
                );
            }

            // 3. If it's OPEN, update the status to RESOLVED
            ticket.setStatus(TicketStatus.RESOLVED);

            // 4. Save the updated ticket back to the database
            Ticket updatedTicket = ticketRepository.save(ticket);

            // 5. Return a 200 OK response containing the updated ticket
            return ResponseEntity.ok(updatedTicket);

        } else {
            // If no ticket was found with that ID, return a 404 Not Found response
            return ResponseEntity.notFound().build();
        }
    }
}



