package gui;

import clases.*;
import gestion.GestionVenta;
import gestion.Sistema;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import utilitario.EscritorioPersonalizado;
import utilitario.Fechas;
import utilitario.Ui;

public class frmAvanceObra extends javax.swing.JFrame {

    private final Sistema sis;
    private JSpinner[] spn;
    private boolean cargando = false;

    public frmAvanceObra(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cambiarProyecto();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Empleado e = sis.sesion;
        Proyecto[] proyectos = sis.proyectos.obtenerProyectos();
        if (e.getRol().equals(Usuario.INGENIERO) && !e.getCodProyecto().isEmpty()) {
            Proyecto propio = sis.proyectos.buscar(e.getCodProyecto());
            proyectos = propio == null ? new Proyecto[0] : new Proyecto[]{propio};
        }
        cboProyecto.setModel(new DefaultComboBoxModel<>(proyectos));
        spn = new JSpinner[]{spnEstructuras, spnAlbanileria, spnInstalaciones, spnAcabados};
        for (JSpinner s : spn) s.setModel(new SpinnerNumberModel(0.0, 0.0, 100.0, 1.0));
        barra.setStringPainted(true);
        Ui.configurarTabla(tbAvance, "Torre", "Estructuras %", "Albañilería %", "Instalaciones %", "Acabados %", "Avance ponderado %");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        lblTorre = new javax.swing.JLabel();
        cboTorre = new javax.swing.JComboBox<>();
        lblEstructuras = new javax.swing.JLabel();
        spnEstructuras = new javax.swing.JSpinner();
        lblAlbanileria = new javax.swing.JLabel();
        spnAlbanileria = new javax.swing.JSpinner();
        lblInstalaciones = new javax.swing.JLabel();
        spnInstalaciones = new javax.swing.JSpinner();
        lblAcabados = new javax.swing.JLabel();
        spnAcabados = new javax.swing.JSpinner();
        btnRegistrar = new javax.swing.JButton();
        lblPonderado = new javax.swing.JLabel();
        barra = new javax.swing.JProgressBar();
        jScrollPane16 = new javax.swing.JScrollPane();
        tbAvance = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Registro de Avance de Obra :.");
        setPreferredSize(new java.awt.Dimension(700, 570));
        getContentPane().setLayout(null);

        lblProyecto.setText("Proyecto");

        cboProyecto.addActionListener(this::cboProyectoActionPerformed);

        lblTorre.setText("Torre");

        cboTorre.addActionListener(this::cboTorreActionPerformed);

        lblEstructuras.setText("Estructuras (%) - peso 35%");


        lblAlbanileria.setText("Albañilería (%) - peso 25%");


        lblInstalaciones.setText("Instalaciones (%) - peso 20%");


        lblAcabados.setText("Acabados (%) - peso 20%");


        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/obra.png"))); // NOI18N
        btnRegistrar.setText("Registrar avance");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        lblPonderado.setText("Avance ponderado de la torre:");


        jScrollPane16.setViewportView(tbAvance);

        tbAvance.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(20, 20, 120, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(145, 18, 400, 26);
        getContentPane().add(lblTorre);
        lblTorre.setBounds(20, 54, 120, 22);
        getContentPane().add(cboTorre);
        cboTorre.setBounds(145, 52, 100, 26);
        getContentPane().add(lblEstructuras);
        lblEstructuras.setBounds(20, 90, 330, 22);
        getContentPane().add(spnEstructuras);
        spnEstructuras.setBounds(355, 88, 90, 26);
        getContentPane().add(lblAlbanileria);
        lblAlbanileria.setBounds(20, 124, 330, 22);
        getContentPane().add(spnAlbanileria);
        spnAlbanileria.setBounds(355, 122, 90, 26);
        getContentPane().add(lblInstalaciones);
        lblInstalaciones.setBounds(20, 158, 330, 22);
        getContentPane().add(spnInstalaciones);
        spnInstalaciones.setBounds(355, 156, 90, 26);
        getContentPane().add(lblAcabados);
        lblAcabados.setBounds(20, 192, 330, 22);
        getContentPane().add(spnAcabados);
        spnAcabados.setBounds(355, 190, 90, 26);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(20, 238, 170, 34);
        getContentPane().add(lblPonderado);
        lblPonderado.setBounds(205, 244, 200, 22);
        getContentPane().add(barra);
        barra.setBounds(410, 242, 240, 26);
        getContentPane().add(jScrollPane16);
        jScrollPane16.setBounds(20, 290, 650, 220);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void cboTorreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTorreActionPerformed
        cargarTorre();
    }//GEN-LAST:event_cboTorreActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private Proyecto proyecto() { return (Proyecto) cboProyecto.getSelectedItem(); }

    private void cambiarProyecto() {
        cargando = true;
        cboTorre.removeAllItems();
        Proyecto p = proyecto();
        if (p != null) for (int t = 1; t <= p.getTorres(); t++) cboTorre.addItem(Proyecto.nombreTorre(t));
        cargando = false;
        cargarTabla();
        cargarTorre();
    }

    private void cargarTabla() {
        var m = Ui.modelo(tbAvance);
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (int t = 1; t <= p.getTorres(); t++) {
            AvanceObra a = sis.avances.obtener(p.getCodigo(), Proyecto.nombreTorre(t));
            m.addRow(new Object[]{a.getTorre(), a.getPorcentaje(0), a.getPorcentaje(1), a.getPorcentaje(2), a.getPorcentaje(3),
                String.format("%.1f", a.getPonderado())});
        }
    }

    private void cargarTorre() {
        if (cargando) return;
        Proyecto p = proyecto();
        String torre = (String) cboTorre.getSelectedItem();
        if (p == null || torre == null) return;
        AvanceObra a = sis.avances.obtener(p.getCodigo(), torre);
        for (int i = 0; i < 4; i++) spn[i].setValue(a.getPorcentaje(i));
        actualizarBarra(a.getPonderado());
    }

    private void actualizarBarra(double v) {
        barra.setValue((int) Math.round(v));
        barra.setString(String.format("%.1f%%", v));
    }

    private void registrar() {
        Proyecto p = proyecto();
        String torre = (String) cboTorre.getSelectedItem();
        if (p == null || torre == null) { Ui.error(this, "Seleccione un proyecto y una torre."); return; }
        AvanceObra a = sis.avances.obtener(p.getCodigo(), torre);
        StringBuilder errores = new StringBuilder();
        int registrados = 0;
        for (int i = 0; i < 4; i++) {
            double nuevo = ((Number) spn[i].getValue()).doubleValue();
            if (Math.abs(nuevo - a.getPorcentaje(i)) < 0.0001) continue;
            String err = sis.avances.registrar(sis.sesion.getUsuario(), p.getCodigo(), torre, i, nuevo, sis.getHoy());
            if (err != null) errores.append("- ").append(err).append("\n");
            else registrados++;
        }
        cargarTabla();
        cargarTorre();
        if (errores.length() > 0) Ui.error(this, errores.toString());
        else if (registrados == 0) Ui.info(this, "No hay cambios que registrar.");
        else Ui.info(this, "Avance registrado. Avance ponderado de la Torre " + torre + ": "
                + String.format("%.1f%%", sis.avances.ponderadoTorre(p.getCodigo(), torre)));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar barra;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboTorre;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JLabel lblAcabados;
    private javax.swing.JLabel lblAlbanileria;
    private javax.swing.JLabel lblEstructuras;
    private javax.swing.JLabel lblInstalaciones;
    private javax.swing.JLabel lblPonderado;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblTorre;
    private javax.swing.JSpinner spnAcabados;
    private javax.swing.JSpinner spnAlbanileria;
    private javax.swing.JSpinner spnEstructuras;
    private javax.swing.JSpinner spnInstalaciones;
    private javax.swing.JTable tbAvance;
    // End of variables declaration//GEN-END:variables
}
