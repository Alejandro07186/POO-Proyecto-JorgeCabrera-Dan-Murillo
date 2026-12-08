/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
*@author Jorge Cabrera
*
*/
package Modelo;

public class TicketCreditos extends TicketAtencion {
    private static int contadorCreditos = 0;
    private int plazoMeses; // entre 6 y 60

    public TicketCreditos(String nombreCliente, String segmento, double montoOperacion,
                          boolean comprobanteImpreso, boolean notificacionSms,
                          boolean monedaExtranjera, int plazoMeses) {
        super(generarCodigo(), nombreCliente, segmento, montoOperacion,
              comprobanteImpreso, notificacionSms, monedaExtranjera);
        setPlazoMeses(plazoMeses);
    }

    private static String generarCodigo() {
        contadorCreditos++;
        return String.format("R-%02d", contadorCreditos);
    }

    public int getPlazoMeses() {
        return plazoMeses;
    }

    public final void setPlazoMeses(int plazoMeses) {
        verificarNoAtendido();
        if (plazoMeses < 6 || plazoMeses > 60) {
            throw new IllegalArgumentException("El plazo en meses debe estar entre 6 y 60.");
        }
        this.plazoMeses = plazoMeses;
    }

    @Override
    public double calcularComision() {
        double comisionBase = getMontoOperacion() * 0.015; // 1.5%
        return aplicarCargosYExoneracion(comisionBase);
    }

    @Override
    public int obtenerNivelPrioridad() {
        if (getMontoOperacion() >= 50000.00) {
            return 1;
        }
        return 2;
    }

    @Override
    public String getTipoGestion() {
        return "Asesoría de Créditos (" + plazoMeses + " meses)";
    }
}
