package com.ticketSystem.application;

import com.ticketSystem.model.Ticket;
import com.ticketSystem.service.TicketService;

import java.util.List;

public class ListTicketUseCase {
    private final TicketService ticketService;

    public ListTicketUseCase(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public List<Ticket> execute() {
        return ticketService.listarTicket();
    }
}
