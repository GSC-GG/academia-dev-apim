package infraestructure.persistence;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

import application.repositories.SupportTicketQueue;
import domain.entities.SupportTicket;

public class SupportTicketQueueInMemory implements SupportTicketQueue {

    private Deque<SupportTicket> tickets = new ArrayDeque<>();

    @Override
    public SupportTicket addTicket(SupportTicket ticket) {
        tickets.add(ticket);
        return ticket;
    }

    @Override
    public SupportTicket nextTicket() throws NoSuchElementException {
        return tickets.pop();
    }
    
}
