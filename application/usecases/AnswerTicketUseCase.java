package application.usecases;

import application.repositories.SupportTicketQueue;
import domain.entities.SupportTicket;

public class AnswerTicketUseCase {
    
    private final SupportTicketQueue supportTicketQueue;

    public AnswerTicketUseCase(SupportTicketQueue supportTicketQueue) {
        this.supportTicketQueue = supportTicketQueue;
    }

    public SupportTicket answerTicket() {
        return supportTicketQueue.nextTicket()
                .orElse(null);
    }
}
