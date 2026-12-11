/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
*@author Jorge Cabrera
*
*/
package Modelo;

public class TicketPlataforma extends TicketAtencion {
    private static int contadorPlataforma = 0;
    private boolean solicitaTarjetaAdicional;

    public TicketPlataforma(String nombreCliente, String segmento, double montoOperacion,
                            boolean comprobanteImpreso, boolean notificacionSms,
                            boolean monedaExtranjera, boolean solicitaTarjetaAdicional) {
        super(generarCodigo(), nombreCliente, segmento, montoOperacion,
              comprobanteImpreso, notificacionSms, monedaExtranjera);
        setSolicitaTarjetaAdicional(solicitaTarjetaAdicional);
    }

    private static String generarCodigo() {
        contadorPlataforma++;
        return String.format("P-%02d", contadorPlataforma);
    }

    public boolean isSolicitaTarjetaAdicional() {
        return solicitaTarjetaAdicional;
    }

    public final void setSolicitaTarjetaAdicional(boolean solicitaTarjetaAdicional) {
        verificarNoAtendido();
        this.solicitaTarjetaAdicional = solicitaTarjetaAdicional;
    }

    @Override
    public double calcularComision() {
        double comisionBase = 100.00;
        if (solicitaTarjetaAdicional) {
            comisionBase += 150.00;
        }
        return aplicarCargosYExoneracion(comisionBase);
    }

    @Override
    public int obtenerNivelPrioridad() {
        if ("VIP".equals(getSegmento())) {
            return 1;
        }
        if ("PREFERENCIAL".equals(getSegmento())) {
            return 2;
        }
        return 3;
    }

    @Override
    public String getTipoGestion() {
        return "Plataforma de Servicios";
    }
}