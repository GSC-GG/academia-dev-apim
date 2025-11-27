package application.repositories;

import domain.entities.SupportTicket;

public interface SupportTicketQueue {
    public SupportTicket addTicket(SupportTicket ticket);
    public SupportTicket nextTicket();
}
