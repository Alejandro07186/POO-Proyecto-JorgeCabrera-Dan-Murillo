/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 * Clase abstracta base para los tickets de atención bancaria.
 * @author GF63
 * @author Jorge Cabrera
 */
public abstract class TicketAtencion {
    private String numeroTurno; // 'C-01' Caja, 'P-01' Plataforma, 'R-01' Créditos
    private String nombreCliente;
    private String segmento; // 'REGULAR', 'PREFERENCIAL', 'VIP'
    private double montoOperacion;
    private boolean comprobanteImpreso;
    private boolean notificacionSms;
    private boolean monedaExtranjera;
    private boolean atendido;

    public TicketAtencion(String numeroTurno, String nombreCliente, String segmento,
                          double montoOperacion, boolean comprobanteImpreso,
                          boolean notificacionSms, boolean monedaExtranjera) {
        this.atendido = false;
        setNumeroTurno(numeroTurno);
        setNombreCliente(nombreCliente);
        setSegmento(segmento);
        setMontoOperacion(montoOperacion);
        setComprobanteImpreso(comprobanteImpreso);
        setNotificacionSms(notificacionSms);
        setMonedaExtranjera(monedaExtranjera);
    }

    protected void verificarNoAtendido() {
        if (this.atendido) {
            throw new IllegalArgumentException("El ticket " + numeroTurno + " ya fue atendido y no puede modificarse.");
        }
    }

    // --- Getters y Setters con encapsulamiento estricto ---

    public String getNumeroTurno() {
        return numeroTurno;
    }

    public final void setNumeroTurno(String numeroTurno) {
        verificarNoAtendido();
        if (numeroTurno == null || numeroTurno.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de turno no puede estar vacío.");
        }
        this.numeroTurno = numeroTurno.trim().toUpperCase();
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public final void setNombreCliente(String nombreCliente) {
        verificarNoAtendido();
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public String getSegmento() {
        return segmento;
    }

    public final void setSegmento(String segmento) {
        verificarNoAtendido();
        if (segmento == null) {
            throw new IllegalArgumentException("El segmento del cliente es obligatorio.");
        }
        String seg = segmento.trim().toUpperCase();
        if (!seg.equals("REGULAR") && !seg.equals("PREFERENCIAL") && !seg.equals("VIP")) {
            throw new IllegalArgumentException("Segmento inválido. Debe ser REGULAR, PREFERENCIAL o VIP.");
        }
        this.segmento = seg;
    }

    public double getMontoOperacion() {
        return montoOperacion;
    }

    public final void setMontoOperacion(double montoOperacion) {
        verificarNoAtendido();
        if (montoOperacion <= 0.00) {
            throw new IllegalArgumentException("El monto de la operación debe ser mayor a L. 0.00.");
        }
        this.montoOperacion = montoOperacion;
    }

    public boolean isComprobanteImpreso() {
        return comprobanteImpreso;
    }

    public final void setComprobanteImpreso(boolean comprobanteImpreso) {
        verificarNoAtendido();
        this.comprobanteImpreso = comprobanteImpreso;
    }

    public boolean isNotificacionSms() {
        return notificacionSms;
    }

    public final void setNotificacionSms(boolean notificacionSms) {
        verificarNoAtendido();
        this.notificacionSms = notificacionSms;
    }

    public boolean isMonedaExtranjera() {
        return monedaExtranjera;
    }

    public final void setMonedaExtranjera(boolean monedaExtranjera) {
        verificarNoAtendido();
        this.monedaExtranjera = monedaExtranjera;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void setAtendido(boolean atendido) {
        if (this.atendido && !atendido) {
            throw new IllegalArgumentException("Un ticket atendido no puede volver a estado pendiente.");
        }
        this.atendido = atendido;
    }

    // --- Lógica compartida de cargos extra y exoneración VIP ---

    protected double aplicarCargosYExoneracion(double comisionBase) {
        if ("VIP".equals(this.segmento)) {
            return 0.00;
        }
        double total = comisionBase;
        if (this.notificacionSms) {
            total += 10.00;
        }
        if (this.monedaExtranjera) {
            total += 35.00;
        }
        return total;
    }

    // --- Métodos abstractos (Polimorfismo) ---

    public abstract double calcularComision();

    public abstract int obtenerNivelPrioridad();

    public abstract String getTipoGestion();
}

