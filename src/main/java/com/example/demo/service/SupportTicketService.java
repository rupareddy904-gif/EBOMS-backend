package com.example.demo.service;

import com.example.demo.entity.SupportTicket;
import java.util.List;
import java.util.Optional;

public interface SupportTicketService {

    SupportTicket saveTicket(SupportTicket ticket);

    List<SupportTicket> getAllTickets();

    Optional<SupportTicket> getTicketById(Long id);

    SupportTicket updateTicket(Long id, SupportTicket ticket);

    void deleteTicket(Long id);
}