package com.ticketSystem.config;

import com.ticketSystem.repository.ITicketRepository;
import com.ticketSystem.repository.TicketRepositoryJdbc;
import com.ticketSystem.service.TicketService;

public class ApplicationConfig {

    private final ITicketRepository ticketRepository;
    private final TicketService ticketService;

    public ApplicationConfig() {

        // Infraestructura
        this.ticketRepository = new TicketRepositoryJdbc();

        // Servicios
        this.ticketService = new TicketService(ticketRepository);
    }

    public TicketService ticketService() {
        return ticketService;
    }


}
