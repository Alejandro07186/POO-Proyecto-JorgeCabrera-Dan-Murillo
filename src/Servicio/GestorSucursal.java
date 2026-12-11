/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

    package Servicio;

import Modelo.TicketAtencion;
import java.util.ArrayList;
import java.util.List;

/**
 * Administra la cola de espera, el historial de atención y las métricas de la sucursal.
 * @author Jorge Cabrera
 */
public class GestorSucursal {
    private final List<TicketAtencion> colaEspera;
    private final List<TicketAtencion> historialAtendidos;
    private double totalComisionesRecaudadas;

    public GestorSucursal() {
        this.colaEspera = new ArrayList<>();
        this.historialAtendidos = new ArrayList<>();
        this.totalComisionesRecaudadas = 0.00;
    }

    public void encolarTicket(TicketAtencion ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("El ticket no puede ser nulo.");
        }
        if (ticket.isAtendido()) {
            throw new IllegalArgumentException("No se puede encolar un ticket que ya fue atendido.");
        }
        colaEspera.add(ticket);
    }

    /**
     * Localiza en colaEspera el ticket con mayor prioridad (menor número),
     * calcula su comisión polimórficamente, lo marca como atendido y lo transfiere al historial.
     * @return El ticket atendido, o null si la cola está vacía.
     */
    public TicketAtencion atenderSiguientePorPrioridad() {
        if (colaEspera.isEmpty()) {
            return null;
        }

        TicketAtencion seleccionado = colaEspera.get(0);
        for (TicketAtencion actual : colaEspera) {
            if (actual.obtenerNivelPrioridad() < seleccionado.obtenerNivelPrioridad()) {
                seleccionado = actual;
            }
        }

        double comision = seleccionado.calcularComision();
        seleccionado.setAtendido(true);

        colaEspera.remove(seleccionado);
        historialAtendidos.add(seleccionado);
        totalComisionesRecaudadas += comision;

        return seleccionado;
    }

    public List<TicketAtencion> getColaEspera() {
        return new ArrayList<>(colaEspera);
    }

    public List<TicketAtencion> getHistorialAtendidos() {
        return new ArrayList<>(historialAtendidos);
    }

    public int getConteoPendientes() {
        return colaEspera.size();
    }

    public int getConteoAtendidos() {
        return historialAtendidos.size();
    }

    public double getTotalComisionesRecaudadas() {
        return totalComisionesRecaudadas;
    }
}

