/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author GF63
 */
public abstract class  TicketAtencion {
  private String numeroTurno;// Atributos privados: numeroTurno (String autogenerado con prefijo según tipo: 'C-01' Caja, 'P-01'Plataforma, 'R-01' Créditos)
  private String nombrecliente; 
  private String segmento;//('REGULAR', 'PREFERENCIAL','VIP') 
  private double montoOperacion;
  private boolean comprobanteImpreso;
  private boolean notificacionSms;
  private boolean monedaExtrajera;
  private boolean atendido;
  
}

