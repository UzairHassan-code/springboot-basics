package com.example.myfirstapp.controller;

import com.example.myfirstapp.model.Ticket;
import com.example.myfirstapp.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 1. Tells Spring: "This class handles web requests and returns JSON"
@RestController
// 2. Sets a base URL for all routes in this file (e.g., localhost:8080/tickets)
@RequestMapping("/tickets")
public class TicketController {

    // 3. Declare the dependency (The Service we just built)
    private final TicketService ticketService;

    // 4. Constructor Injection: Spring hands us the Service automatically
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    // --- Our API Endpoints ---

    // 5. Handles HTTP POST requests to /tickets
    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        // We pass the incoming ticket to the Service layer to handle the rules and saving
        return ticketService.createNewTicket(ticket);
    }

    // 6. Handles HTTP GET requests to /tickets
    @GetMapping
    public List<Ticket> getAllTickets() {
        // We ask the Service layer to fetch the data
        return ticketService.getAllTickets();
    }
}