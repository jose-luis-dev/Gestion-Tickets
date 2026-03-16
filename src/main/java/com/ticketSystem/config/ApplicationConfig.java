package com.ticketSystem.config;

import com.ticketSystem.application.*;
import com.ticketSystem.repository.ITicketRepository;
import com.ticketSystem.repository.TicketRepositoryJdbc;
import com.ticketSystem.service.TicketService;

public class ApplicationConfig {

    private final ITicketRepository ticketRepository;
    private final TicketService ticketService;

    private final CreateTicketUseCase createTicketUseCase;
    private final ListTicketUseCase listTicketUseCase;
    private final UpdateTicketStatusUseCase updateTicketStatusUseCase;
    private final UpdateTicketPriorityUseCase updateTicketPriorityUseCase;
    private final DeleteTicketUseCase deleteTicketUseCase;
    private final TicketStatisticsUseCase ticketStatisticsUseCase;
    private final GetTicketByUseCase getTicketByUseCase;

    public ApplicationConfig() {
        // Infraestructura
        this.ticketRepository = new TicketRepositoryJdbc();
        // Servicios
        this.ticketService = new TicketService(ticketRepository);

        this.createTicketUseCase = new CreateTicketUseCase(ticketService);
        this.listTicketUseCase = new ListTicketUseCase(ticketService);
        this.updateTicketStatusUseCase = new UpdateTicketStatusUseCase(ticketService);
        this.updateTicketPriorityUseCase = new UpdateTicketPriorityUseCase(ticketService);
        this.deleteTicketUseCase = new DeleteTicketUseCase(ticketService);
        this.ticketStatisticsUseCase = new TicketStatisticsUseCase(ticketService);
        this.getTicketByUseCase = new GetTicketByUseCase(ticketService);
    }

    public TicketService ticketService() {
        return ticketService;
    }

    public CreateTicketUseCase createTicketUseCase(){
        return createTicketUseCase;
    }

    public ListTicketUseCase listTicketUseCase() {
        return listTicketUseCase;
    }

    public UpdateTicketStatusUseCase updateTicketStatusUseCase() {
        return updateTicketStatusUseCase;
    }

    public UpdateTicketPriorityUseCase updateTicketPriorityUseCase() {
        return updateTicketPriorityUseCase;
    }

    public DeleteTicketUseCase deleteTicketUseCase() {
        return deleteTicketUseCase;
    }

    public TicketStatisticsUseCase ticketStatisticsUseCase() {
        return ticketStatisticsUseCase;
    }

    public GetTicketByUseCase getTicketByUseCase() {
        return getTicketByUseCase;
    }
}
