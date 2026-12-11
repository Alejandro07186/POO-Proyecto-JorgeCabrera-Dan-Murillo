/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Vistas;

import Servicio.GestorSucursal;
/**
 *
 * @author GF63
 */
public class Despacho extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Despacho.class.getName());


private GestorSucursal gestor;
private Turno vistaTurno;
private ControlesSelecion vistaControles;
private Dobletabla vistaTablas;

public Despacho() {
        initComponents();
        this.gestor = new GestorSucursal();
        this.vistaTurno = new Turno();
        this.vistaControles = new ControlesSelecion();
        this.vistaTablas = new Dobletabla();

    
        int espacio = 10;
        this.vistaTurno.setLocation(espacio, espacio);
        this.vistaControles.setLocation(this.vistaTurno.getX() + this.vistaTurno.getWidth() + espacio, espacio);
        this.setLocation(this.vistaControles.getX() + this.vistaControles.getWidth() + espacio, espacio);
        this.vistaTablas.setLocation(espacio, this.vistaControles.getY() + this.vistaControles.getHeight() + espacio);
        this.vistaTurno.setVisible(true);
        this.vistaControles.setVisible(true);
        this.vistaTablas.setVisible(true); 
        actualizarEtiquetasMetricas();
    }

    private void actualizarEtiquetasMetricas() {
        if (gestor != null) {
            jLabel4.setText(String.valueOf(gestor.getConteoPendientes()));
            jLabel5.setText(String.valueOf(gestor.getConteoAtendidos()));
            jLabel3.setText(String.format("%.2f", gestor.getTotalComisionesRecaudadas()));
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButton1.setText("Generar turno");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jButton2.setText("Atender Cliente");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setText("Pendientes");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setText("Atendidos");

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel3.setText("0");

        jLabel4.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel4.setText("0");

        jLabel5.setFont(new java.awt.Font("Segoe UI Emoji", 1, 24)); // NOI18N
        jLabel5.setText("0");

        jLabel6.setBackground(new java.awt.Color(204, 255, 153));
        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setText("Comisiones recaudadas");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(34, 34, 34)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(110, 110, 110)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(0, 0, Short.MAX_VALUE))))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(147, 147, 147)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(10, 10, 10))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4))
                        .addGap(101, 101, 101))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5))
                        .addGap(34, 34, 34)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel3))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
                                        
        if (gestor == null || vistaTablas == null) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "El gestor o la ventana de tablas no están conectados.",
                "Aviso",
                javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (gestor.getConteoPendientes() == 0) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "No hay clientes pendientes por atender.",
                "Cola vacía",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

       
        Modelo.TicketAtencion atendido = gestor.atenderSiguientePorPrioridad();
        if (atendido != null) {
            double comision = atendido.calcularComision();
            vistaTablas.agregarFilaAtendido(atendido, comision);
            actualizarEtiquetasMetricas();
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {if (vistaTurno == null || vistaControles == null || vistaTablas == null) {
                javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Las ventanas Turno, ControlesSelecion o Dobletabla no estan conectadas.",
                    "Aviso",
                    javax.swing.JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String cliente = vistaTurno.getNombreCliente();
            double monto = vistaTurno.getMontoOperacion();
            String tramite = vistaTurno.getTipoTramite();

            String segmento = vistaControles.getSegmento();
            boolean comp = vistaControles.isComprobanteImpreso();
            boolean sms = vistaControles.isNotificacionSms();
            boolean ext = vistaControles.isMonedaExtranjera();
            boolean tarjeta = vistaControles.isTarjetaAdicional();
            String mov = vistaControles.getTipoMovimiento();
            int plazo = vistaControles.getPlazoMeses();

            Modelo.TicketAtencion ticket;
            if ("Asesoria de credito".equalsIgnoreCase(tramite)) {
                ticket = new Modelo.TicketCreditos(cliente, segmento, monto, comp, sms, ext, plazo);
            } else if ("Plataforma de servicios".equalsIgnoreCase(tramite)) {
                ticket = new Modelo.TicketPlataforma(cliente, segmento, monto, comp, sms, ext, tarjeta);
            } else {
                ticket = new Modelo.TicketCaja(cliente, segmento, monto, comp, sms, ext, mov);
            }

            gestor.encolarTicket(ticket);
            vistaTablas.agregarFilaEspera(ticket);
            actualizarEtiquetasMetricas();
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "El monto debe ser un número válido.",
                "Error de validación",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        } catch (IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Error de validacion",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
      
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Despacho().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    // End of variables declaration//GEN-END:variables
}
