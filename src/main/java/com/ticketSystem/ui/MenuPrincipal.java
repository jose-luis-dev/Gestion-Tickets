package com.ticketSystem.ui;

import com.ticketSystem.application.*;
import com.ticketSystem.config.ApplicationConfig;
import com.ticketSystem.enums.EstadoOperacional;
import com.ticketSystem.enums.Prioridad;
import com.ticketSystem.enums.RolUsuario;
import com.ticketSystem.model.Ticket;
import com.ticketSystem.model.Usuario;
import com.ticketSystem.service.TicketService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MenuPrincipal {

    private Scanner t = new Scanner(System.in);

    ApplicationConfig config = new ApplicationConfig();
    CreateTicketUseCase createTicketUseCase = config.createTicketUseCase();
    ListTicketUseCase listTicketUseCase = config.listTicketUseCase();
    GetTicketByUseCase getTicketByUseCase = config.getTicketByUseCase();
    UpdateTicketStatusUseCase updateTicketStatusUseCase = config.updateTicketStatusUseCase();
    UpdateTicketPriorityUseCase updateTicketPriorityUseCase = config.updateTicketPriorityUseCase();
    DeleteTicketUseCase deleteTicketUseCase = config.deleteTicketUseCase();
    TicketStatisticsUseCase ticketStatisticsUseCase = config.ticketStatisticsUseCase();

    public void muestraMenu(){
        boolean salir = false;
        while (!salir) {
            mostrarOpciones();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1 -> crearTicketUI();
                case 2 -> listarTicketUI();
                case 3 -> buscarTicketUI();
                case 4 -> cambiarEstadoUI();
                case 5 -> cambiarPrioridadUI();
                case 6 -> mostrarEstadisticasUI();
                case 7 -> eliminarTicketUI();
                case 8 -> {
                    salir = true;
                    System.out.println(">> Saliendo del sistema.");
                }
                default -> System.out.println(">> Opción inválida");
            }
        }
        t.close();
    }

    // ---------------- UI METHODS ------------------

    private void crearTicketUI(){
        System.out.print("Titulo: ");
        String titulo = t.nextLine();

        System.out.print("Descripción: ");
        String descripcion = t.nextLine();

        Ticket ticket = createTicketUseCase.execute(titulo, descripcion);
        System.out.println("Ticket creado con Id: " + ticket.getIdTicket());
    }

    private void listarTicketUI(){
        List<Ticket> tickets = listTicketUseCase.execute();

        if (tickets.isEmpty()){
            System.out.println("No hay tickets.");
            return;
        }
        tickets.forEach(Ticket::mostrarDetalle);
    }

    private void buscarTicketUI(){
        System.out.print("ID del ticket: ");
        int id = Integer.parseInt(t.nextLine());

        Ticket ticket = getTicketByUseCase.execute(id);

        if (ticket == null){
            System.out.println("Ticket no encontrado.");
        }else {
            ticket.mostrarDetalle();
        }
    }

    private void cambiarEstadoUI(){
        System.out.print("ID del ticket: ");
        int id = Integer.parseInt(t.nextLine());

        System.out.print("Nuevo estado (ABIERTO, EN_PROCESO, CERRADO, CANCELADO): ");
        EstadoOperacional estado = EstadoOperacional.valueOf(t.nextLine().toUpperCase().replace(" ", "_"));

        try {
            updateTicketStatusUseCase.execute(id,estado);
            System.out.println("Estado actualizado");
        }catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

    }

    private void cambiarPrioridadUI(){
        System.out.print("ID del ticket: ");
        int id = Integer.parseInt(t.nextLine());

        System.out.print("Nueva prioridad (ALTA, MEDIA, BAJA): ");
        Prioridad prioridad = Prioridad.valueOf(t.nextLine().toUpperCase());

        try {
            updateTicketPriorityUseCase.execute(id, prioridad);
            System.out.println("Prioridad actualizado");
        }catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void mostrarEstadisticasUI(){
        Map<String, Integer> stats = ticketStatisticsUseCase.execute();

        System.out.println("TOTAL: " + stats.get("TOTAL"));
        System.out.println("ABIERTOS: " + stats.get("ABIERTOS"));
        System.out.println("EN_PROCESO: " + stats.get("EN_PROCESO"));
        System.out.println("CERRADOS: " + stats.get("CERRADO"));
        System.out.println("CANCELADOS: " + stats.get("CANCELADOS"));
    }

    private void eliminarTicketUI(){
        Usuario usuarioActual = new Usuario(1, "Luis", "123456", RolUsuario.ADMIN);

        System.out.print("ID ticket a eliminar: ");
        int id = Integer.parseInt(t.nextLine());

        try {
            deleteTicketUseCase.execute(id, usuarioActual);
            System.out.println("Ticket eliminado");
        }catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }


    private void mostrarOpciones(){
        System.out.print("""
                \t1. Crear ticket
                \t2. Listar tickets
                \t3. Buscar ticket
                \t4. Cambiar estado
                \t5. Cambiar prioridad
                \t6. Estadísticas
                \t7. Eliminar Ticket
                \t8. Salir
                Escoje una opción:\s""");
    }

    private int leerOpcion() {
        int opcion = 0;
        try {
            opcion = Integer.parseInt(t.nextLine());
        }catch (NumberFormatException e){
            // Si el usuario ingresa texto en lugar de un número
            opcion = 0; // Valor inválido por defecto
        }
        return opcion;
    }
}
