
package com.example.demo.controller;

import com.example.demo.dto.SupportTicketRequestDto;
import com.example.demo.entity.SupportTicket;
import com.example.demo.service.SupportTicketService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tickets")
public class SupportTicketController {

    private final SupportTicketService supportTicketService;

    public SupportTicketController(SupportTicketService supportTicketService) {
        this.supportTicketService = supportTicketService;
    }

    // Add support ticket with validation
    @PostMapping
    public SupportTicket saveTicket(
            @Valid @RequestBody SupportTicketRequestDto dto) {

        SupportTicket ticket = new SupportTicket();

        ticket.setCustomerName(dto.getCustomerName());
        ticket.setSubject(dto.getSubject());
        ticket.setDescription(dto.getDescription());
        ticket.setPriority(dto.getPriority());
        ticket.setStatus(dto.getStatus());

        return supportTicketService.saveTicket(ticket);
    }

    // Get all tickets
    @GetMapping
    public List<SupportTicket> getAllTickets() {
        return supportTicketService.getAllTickets();
    }

    // Get ticket by ID
    @GetMapping("/{id}")
    public Optional<SupportTicket> getTicketById(@PathVariable Long id) {
        return supportTicketService.getTicketById(id);
    }

    // Update ticket
    @PutMapping("/{id}")
    public SupportTicket updateTicket(
            @PathVariable Long id,
            @RequestBody SupportTicket ticket) {
        return supportTicketService.updateTicket(id, ticket);
    }

    // Delete ticket
    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable Long id) {
        supportTicketService.deleteTicket(id);
        return "Support ticket deleted successfully";
    }
}
