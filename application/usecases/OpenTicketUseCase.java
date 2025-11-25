package application.usecases;

import application.repositories.SupportTicketQueue;
import domain.entities.SupportTicket;

public class OpenTicketUseCase {
    
    private final SupportTicketQueue supportTicketQueue;

    public OpenTicketUseCase(SupportTicketQueue supportTicketQueue) {
        this.supportTicketQueue = supportTicketQueue;
    }

    public SupportTicket openTicket(SupportTicket supportTicket) {
        return supportTicketQueue.addTicket(supportTicket);
    }
}
