package com.example.demo.service.impl;

import com.example.demo.entity.SupportTicket;
import com.example.demo.repository.SupportTicketRepository;
import com.example.demo.service.SupportTicketService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupportTicketServiceImpl implements SupportTicketService {

    private final SupportTicketRepository supportTicketRepository;

    public SupportTicketServiceImpl(
            SupportTicketRepository supportTicketRepository) {
        this.supportTicketRepository = supportTicketRepository;
    }

    @Override
    public SupportTicket saveTicket(SupportTicket ticket) {
        return supportTicketRepository.save(ticket);
    }

    @Override
    public List<SupportTicket> getAllTickets() {
        return supportTicketRepository.findAll();
    }

    @Override
    public Optional<SupportTicket> getTicketById(Long id) {
        return supportTicketRepository.findById(id);
    }

    @Override
    public SupportTicket updateTicket(Long id, SupportTicket ticket) {

        SupportTicket existingTicket = supportTicketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        existingTicket.setCustomerName(ticket.getCustomerName());
        existingTicket.setSubject(ticket.getSubject());
        existingTicket.setDescription(ticket.getDescription());
        existingTicket.setPriority(ticket.getPriority());
        existingTicket.setStatus(ticket.getStatus());

        return supportTicketRepository.save(existingTicket);
    }

    @Override
    public void deleteTicket(Long id) {
        supportTicketRepository.deleteById(id);
    }
}