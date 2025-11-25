package application.repositories;

import java.util.Optional;

import domain.entities.SupportTicket;

public interface SupportTicketQueue {
    public SupportTicket addTicket(SupportTicket ticket);
    public Optional<SupportTicket> nextTicket();
}
