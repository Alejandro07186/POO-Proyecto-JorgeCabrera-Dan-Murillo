/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
*@author Jorge Cabrera
*
*/
package Modelo;

public class TicketCaja extends TicketAtencion {
    private static int contadorCaja = 0;
    private String tipoMovimiento; // "Depósito" o "Retiro"

    public TicketCaja(String nombreCliente, String segmento, double montoOperacion,
                      boolean comprobanteImpreso, boolean notificacionSms,
                      boolean monedaExtranjera, String tipoMovimiento) {
        super(generarCodigo(), nombreCliente, segmento, montoOperacion,
              comprobanteImpreso, notificacionSms, monedaExtranjera);
        setTipoMovimiento(tipoMovimiento);
    }

    private static String generarCodigo() {
        contadorCaja++;
        return String.format("C-%02d", contadorCaja);
    }

    public String getTipoMovimiento() {
        return tipoMovimiento;
    }

    public final void setTipoMovimiento(String tipoMovimiento) {
        verificarNoAtendido();
        if (tipoMovimiento == null) {
            throw new IllegalArgumentException("El tipo de movimiento en caja es obligatorio.");
        }
        String mov = tipoMovimiento.trim();
        if (!mov.equalsIgnoreCase("Depósito") && !mov.equalsIgnoreCase("Deposito")
                && !mov.equalsIgnoreCase("Retiro")) {
            throw new IllegalArgumentException("Tipo de movimiento inválido. Debe ser Depósito o Retiro.");
        }
        this.tipoMovimiento = mov.equalsIgnoreCase("Retiro") ? "Retiro" : "Depósito";
    }

    @Override
    public double calcularComision() {
        double comisionBase = 0.00;
        if ("Retiro".equalsIgnoreCase(tipoMovimiento) && getMontoOperacion() > 10000.00) {
            comisionBase = 25.00;
        }
        return aplicarCargosYExoneracion(comisionBase);
    }

    @Override
    public int obtenerNivelPrioridad() {
        if ("PREFERENCIAL".equals(getSegmento()) || "VIP".equals(getSegmento())) {
            return 1;
        }
        return 2;
    }

    @Override
    public String getTipoGestion() {
        return "Ventanilla / Caja (" + tipoMovimiento + ")";
    }
}
