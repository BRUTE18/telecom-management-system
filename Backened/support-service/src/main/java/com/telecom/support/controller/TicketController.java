package com.telecom.support.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.telecom.support.entity.SupportTicket;
import com.telecom.support.repository.SupportTicketRepository;

@RestController
@RequestMapping("/api/support/tickets")
@CrossOrigin("*")
public class TicketController {

    private final SupportTicketRepository repository;

    public TicketController(SupportTicketRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<SupportTicket> createTicket(@RequestBody SupportTicket ticket) {
        ticket.setStatus("OPEN");
        ticket.setCreatedAt(LocalDateTime.now());
        return ResponseEntity.ok(repository.save(ticket));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<SupportTicket>> getTickets(@PathVariable Long userId) {
        return ResponseEntity.ok(repository.findByUserId(userId));
    }

    @GetMapping("/status/{ticketId}")
    public ResponseEntity<String> getStatus(@PathVariable Long ticketId) {
        SupportTicket ticket = repository.findById(ticketId).orElse(null);
        if (ticket == null) {
            return ResponseEntity.ok("Ticket not found");
        }
        return ResponseEntity.ok(ticket.getStatus());
    }
}