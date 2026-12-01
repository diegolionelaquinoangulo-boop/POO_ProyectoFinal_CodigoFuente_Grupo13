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

public class frmProyectos extends javax.swing.JFrame {

    private final Sistema sis;

    public frmProyectos(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cargarTabla();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbProyecto, "Código", "Nombre", "Dirección", "Distrito", "Torres", "Pisos", "Entrega estimada");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        lblDistrito = new javax.swing.JLabel();
        txtDistrito = new javax.swing.JTextField();
        lblTorres = new javax.swing.JLabel();
        txtTorres = new javax.swing.JTextField();
        lblPisos = new javax.swing.JLabel();
        txtPisos = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbProyecto = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Proyectos :.");
        setPreferredSize(new java.awt.Dimension(890, 530));
        getContentPane().setLayout(null);

        lblCodigo.setText("Código");


        lblNombre.setText("Nombre del condominio");


        lblDireccion.setText("Dirección");


        lblDistrito.setText("Distrito");


        lblTorres.setText("Cantidad de torres");


        lblPisos.setText("Cantidad de pisos");


        lblFecha.setText("Entrega estimada (dd/MM/aaaa)");


        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnRegistrar.setText("Registrar");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        jScrollPane2.setViewportView(tbProyecto);

        tbProyecto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbProyecto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbProyectoMouseClicked(evt);
            }
        });
        tbProyecto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbProyectoKeyReleased(evt);
            }
        });

        getContentPane().add(lblCodigo);
        lblCodigo.setBounds(20, 20, 140, 22);
        getContentPane().add(txtCodigo);
        txtCodigo.setBounds(165, 18, 110, 26);
        getContentPane().add(lblNombre);
        lblNombre.setBounds(20, 54, 140, 22);
        getContentPane().add(txtNombre);
        txtNombre.setBounds(165, 52, 250, 26);
        getContentPane().add(lblDireccion);
        lblDireccion.setBounds(20, 88, 140, 22);
        getContentPane().add(txtDireccion);
        txtDireccion.setBounds(165, 86, 250, 26);
        getContentPane().add(lblDistrito);
        lblDistrito.setBounds(20, 122, 140, 22);
        getContentPane().add(txtDistrito);
        txtDistrito.setBounds(165, 120, 180, 26);
        getContentPane().add(lblTorres);
        lblTorres.setBounds(450, 20, 190, 22);
        getContentPane().add(txtTorres);
        txtTorres.setBounds(645, 18, 70, 26);
        getContentPane().add(lblPisos);
        lblPisos.setBounds(450, 54, 190, 22);
        getContentPane().add(txtPisos);
        txtPisos.setBounds(645, 52, 70, 26);
        getContentPane().add(lblFecha);
        lblFecha.setBounds(450, 88, 190, 22);
        getContentPane().add(txtFecha);
        txtFecha.setBounds(645, 86, 110, 26);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(20, 168, 125, 32);
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(155, 168, 130, 32);
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(295, 168, 120, 32);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(425, 168, 110, 32);
        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(20, 215, 840, 265);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        actualizar();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        eliminar();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void tbProyectoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbProyectoMouseClicked
        seleccionar();
    }//GEN-LAST:event_tbProyectoMouseClicked

    private void tbProyectoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbProyectoKeyReleased
        seleccionar();
    }//GEN-LAST:event_tbProyectoKeyReleased

    private void cargarTabla() {
        var m = Ui.modelo(tbProyecto);
        m.setRowCount(0);
        for (Proyecto p : sis.proyectos.obtenerProyectos())
            m.addRow(new Object[]{p.getCodigo(), p.getNombre(), p.getDireccion(), p.getDistrito(), p.getTorres(), p.getPisos(),
                Fechas.formatear(p.getFechaEntrega())});
    }

    private Proyecto leer() {
        String codigo = Ui.texto(txtCodigo, "Código").toUpperCase();
        String nombre = Ui.texto(txtNombre, "Nombre del condominio");
        String dir = Ui.texto(txtDireccion, "Dirección");
        String dist = Ui.texto(txtDistrito, "Distrito");
        int torres = Ui.entero(txtTorres, "Cantidad de torres");
        int pisos = Ui.entero(txtPisos, "Cantidad de pisos");
        if (torres < 1 || torres > 10) throw new IllegalArgumentException("La cantidad de torres debe estar entre 1 y 10.");
        if (pisos < 1 || pisos > 40) throw new IllegalArgumentException("La cantidad de pisos debe estar entre 1 y 40.");
        return new Proyecto(codigo, nombre, dir, dist, torres, pisos, Fechas.parsear(Ui.texto(txtFecha, "Fecha estimada de entrega"), "Fecha estimada de entrega"));
    }

    private void registrar() {
        try {
            String err = sis.proyectos.registrar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            limpiar();
            Ui.info(this, "Proyecto registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            String err = sis.proyectos.actualizar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            Ui.info(this, "Proyecto actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        int f = tbProyecto.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione un proyecto de la tabla."); return; }
        String cod = (String) tbProyecto.getValueAt(f, 0);
        if (sis.ventas.tieneVentasProyecto(cod)) {
            Ui.error(this, "No se puede eliminar el proyecto " + cod + " porque tiene ventas registradas.");
            return;
        }
        if (!Ui.confirmar(this, "¿Eliminar el proyecto " + cod + " junto con sus unidades, adicionales y paquetes?")) return;
        for (Unidad u : sis.unidades.porProyecto(cod)) sis.unidades.eliminar(cod, u.getCodigo());
        for (Adicional a : sis.adicionales.porProyecto(cod)) sis.adicionales.eliminar(cod, a.getCodigo());
        for (Paquete p : sis.paquetes.porProyecto(cod)) sis.paquetes.eliminar(cod, p.getCodigo());
        sis.proyectos.eliminar(cod);
        cargarTabla();
        limpiar();
    }

    private void seleccionar() {
        int f = tbProyecto.getSelectedRow();
        if (f < 0) return;
        Proyecto p = sis.proyectos.buscar((String) tbProyecto.getValueAt(f, 0));
        if (p == null) return;
        txtCodigo.setText(p.getCodigo());
        txtCodigo.setEnabled(false);
        txtNombre.setText(p.getNombre());
        txtDireccion.setText(p.getDireccion());
        txtDistrito.setText(p.getDistrito());
        txtTorres.setText(String.valueOf(p.getTorres()));
        txtPisos.setText(String.valueOf(p.getPisos()));
        txtFecha.setText(Fechas.formatear(p.getFechaEntrega()));
    }

    private void limpiar() {
        tbProyecto.clearSelection();
        txtCodigo.setEnabled(true);
        for (JTextField t : new JTextField[]{txtCodigo, txtNombre, txtDireccion, txtDistrito, txtTorres, txtPisos, txtFecha}) t.setText("");
        txtCodigo.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblDistrito;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPisos;
    private javax.swing.JLabel lblTorres;
    private javax.swing.JTable tbProyecto;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDistrito;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPisos;
    private javax.swing.JTextField txtTorres;
    // End of variables declaration//GEN-END:variables
}
