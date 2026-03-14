package com.example.myfirstapp.service;

import com.example.myfirstapp.model.Ticket;
import com.example.myfirstapp.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// 1. @Service puts this class into the Spring Boot warehouse
@Service
public class TicketService {

    // 2. We declare our dependency (The Repository we just made!)
    private final TicketRepository ticketRepository;

    // 3. Constructor Injection: Spring automatically hands us the Repository
    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    // --- Our Business Logic Methods ---

    // Method to save a new ticket
    public Ticket createNewTicket(Ticket ticket) {
        // Business Rule: If a ticket comes in without a status, force it to "OPEN"
        if (ticket.getStatus() == null || ticket.getStatus().isEmpty()) {
            ticket.setStatus("OPEN");
        }

        // We use the magic save() method from our Repository
        return ticketRepository.save(ticket);
    }

    // Method to fetch all tickets
    public List<Ticket> getAllTickets() {
        // We use the magic findAll() method from our Repository
        return ticketRepository.findAll();
    }
}