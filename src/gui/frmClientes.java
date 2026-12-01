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

public class frmClientes extends javax.swing.JFrame {

    private final Sistema sis;

    public frmClientes(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        habilitarConyuge();
        cargarTabla();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbCliente, "DNI", "Nombres", "Apellidos", "Estado civil", "Cónyuge", "Teléfono", "Correo", "Ingreso (S/)", "Modalidad");
        cboEstadoCivil.setModel(new DefaultComboBoxModel<>(Cliente.ESTADOS_CIVILES));
        cboModalidad.setModel(new DefaultComboBoxModel<>(Cliente.MODALIDADES));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDni = new javax.swing.JLabel();
        txtDni = new javax.swing.JTextField();
        lblNombres = new javax.swing.JLabel();
        txtNombres = new javax.swing.JTextField();
        lblApellidos = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        lblEstadoCivil = new javax.swing.JLabel();
        cboEstadoCivil = new javax.swing.JComboBox<>();
        lblDniConyuge = new javax.swing.JLabel();
        txtDniConyuge = new javax.swing.JTextField();
        lblNombreConyuge = new javax.swing.JLabel();
        txtNombreConyuge = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblIngreso = new javax.swing.JLabel();
        txtIngreso = new javax.swing.JTextField();
        lblModalidad = new javax.swing.JLabel();
        cboModalidad = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbCliente = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Clientes :.");
        setPreferredSize(new java.awt.Dimension(1080, 570));
        getContentPane().setLayout(null);

        lblDni.setText("DNI");


        lblNombres.setText("Nombres");


        lblApellidos.setText("Apellidos");


        lblEstadoCivil.setText("Estado civil");

        cboEstadoCivil.addActionListener(this::cboEstadoCivilActionPerformed);

        lblDniConyuge.setText("DNI del cónyuge");


        lblNombreConyuge.setText("Nombre del cónyuge");


        lblTelefono.setText("Teléfono");


        lblCorreo.setText("Correo electrónico");


        lblIngreso.setText("Ingreso mensual familiar (S/)");


        lblModalidad.setText("Modalidad de compra");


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

        jScrollPane4.setViewportView(tbCliente);

        tbCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbClienteMouseClicked(evt);
            }
        });
        tbCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbClienteKeyReleased(evt);
            }
        });

        getContentPane().add(lblDni);
        lblDni.setBounds(20, 20, 100, 22);
        getContentPane().add(txtDni);
        txtDni.setBounds(125, 18, 110, 26);
        getContentPane().add(lblNombres);
        lblNombres.setBounds(20, 54, 100, 22);
        getContentPane().add(txtNombres);
        txtNombres.setBounds(125, 52, 170, 26);
        getContentPane().add(lblApellidos);
        lblApellidos.setBounds(20, 88, 100, 22);
        getContentPane().add(txtApellidos);
        txtApellidos.setBounds(125, 86, 170, 26);
        getContentPane().add(lblEstadoCivil);
        lblEstadoCivil.setBounds(20, 122, 100, 22);
        getContentPane().add(cboEstadoCivil);
        cboEstadoCivil.setBounds(125, 120, 140, 26);
        getContentPane().add(lblDniConyuge);
        lblDniConyuge.setBounds(330, 20, 140, 22);
        getContentPane().add(txtDniConyuge);
        txtDniConyuge.setBounds(475, 18, 110, 26);
        getContentPane().add(lblNombreConyuge);
        lblNombreConyuge.setBounds(330, 54, 140, 22);
        getContentPane().add(txtNombreConyuge);
        txtNombreConyuge.setBounds(475, 52, 190, 26);
        getContentPane().add(lblTelefono);
        lblTelefono.setBounds(330, 88, 140, 22);
        getContentPane().add(txtTelefono);
        txtTelefono.setBounds(475, 86, 110, 26);
        getContentPane().add(lblCorreo);
        lblCorreo.setBounds(330, 122, 140, 22);
        getContentPane().add(txtCorreo);
        txtCorreo.setBounds(475, 120, 200, 26);
        getContentPane().add(lblIngreso);
        lblIngreso.setBounds(700, 20, 190, 22);
        getContentPane().add(txtIngreso);
        txtIngreso.setBounds(895, 18, 120, 26);
        getContentPane().add(lblModalidad);
        lblModalidad.setBounds(700, 54, 190, 22);
        getContentPane().add(cboModalidad);
        cboModalidad.setBounds(895, 52, 150, 26);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(20, 170, 125, 32);
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(155, 170, 130, 32);
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(295, 170, 120, 32);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(425, 170, 110, 32);
        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(20, 215, 1030, 295);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboEstadoCivilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboEstadoCivilActionPerformed
        habilitarConyuge();
    }//GEN-LAST:event_cboEstadoCivilActionPerformed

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

    private void tbClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbClienteMouseClicked
        seleccionar();
    }//GEN-LAST:event_tbClienteMouseClicked

    private void tbClienteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbClienteKeyReleased
        seleccionar();
    }//GEN-LAST:event_tbClienteKeyReleased

    private boolean conConyuge() {
        String ec = (String) cboEstadoCivil.getSelectedItem();
        return ec.equals("Casado") || ec.equals("Conviviente");
    }

    private void habilitarConyuge() {
        boolean c = conConyuge();
        txtDniConyuge.setEnabled(c);
        txtNombreConyuge.setEnabled(c);
        if (!c) { txtDniConyuge.setText(""); txtNombreConyuge.setText(""); }
    }

    private void cargarTabla() {
        var m = Ui.modelo(tbCliente);
        m.setRowCount(0);
        for (Cliente c : sis.clientes.obtenerClientes())
            m.addRow(new Object[]{c.getDni(), c.getNombres(), c.getApellidos(), c.getEstadoCivil(), c.getNombreConyuge(),
                c.getTelefono(), c.getCorreo(), String.format("%,.2f", c.getIngresoMensual()), c.getModalidad()});
    }

    private Cliente leer() {
        String dni = Ui.soloDigitos(txtDni, "DNI", 8);
        String nombres = Ui.texto(txtNombres, "Nombres");
        String apellidos = Ui.texto(txtApellidos, "Apellidos");
        String dniC = "", nomC = "";
        if (conConyuge()) {
            dniC = Ui.soloDigitos(txtDniConyuge, "DNI del cónyuge", 8);
            nomC = Ui.texto(txtNombreConyuge, "Nombre del cónyuge");
        }
        String tel = Ui.soloDigitos(txtTelefono, "Teléfono", 9);
        String correo = Ui.texto(txtCorreo, "Correo electrónico");
        if (!correo.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) throw new IllegalArgumentException("El correo electrónico no es válido.");
        double ingreso = Ui.decimal(txtIngreso, "Ingreso mensual familiar");
        if (ingreso <= 0) throw new IllegalArgumentException("El ingreso mensual familiar debe ser mayor a 0.");
        return Cliente.crear((String) cboModalidad.getSelectedItem(), dni, nombres, apellidos,
                (String) cboEstadoCivil.getSelectedItem(), dniC, nomC, tel, correo, ingreso);
    }

    private void registrar() {
        try {
            String err = sis.clientes.registrar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            limpiar();
            Ui.info(this, "Cliente registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            String err = sis.clientes.reemplazar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            Ui.info(this, "Cliente actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        int f = tbCliente.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione un cliente de la tabla."); return; }
        String dni = (String) tbCliente.getValueAt(f, 0);
        if (sis.ventas.tieneVentasCliente(dni)) {
            Ui.error(this, "No se puede eliminar al cliente porque tiene ventas registradas.");
            return;
        }
        if (!Ui.confirmar(this, "¿Eliminar al cliente con DNI " + dni + "?")) return;
        sis.clientes.eliminar(dni);
        cargarTabla();
        limpiar();
    }

    private void seleccionar() {
        int f = tbCliente.getSelectedRow();
        if (f < 0) return;
        Cliente c = sis.clientes.buscar((String) tbCliente.getValueAt(f, 0));
        if (c == null) return;
        txtDni.setText(c.getDni());
        txtDni.setEnabled(false);
        txtNombres.setText(c.getNombres());
        txtApellidos.setText(c.getApellidos());
        cboEstadoCivil.setSelectedItem(c.getEstadoCivil());
        habilitarConyuge();
        txtDniConyuge.setText(c.getDniConyuge());
        txtNombreConyuge.setText(c.getNombreConyuge());
        txtTelefono.setText(c.getTelefono());
        txtCorreo.setText(c.getCorreo());
        txtIngreso.setText(String.valueOf(c.getIngresoMensual()));
        cboModalidad.setSelectedItem(c.getModalidad());
    }

    private void limpiar() {
        tbCliente.clearSelection();
        txtDni.setEnabled(true);
        for (JTextField t : new JTextField[]{txtDni, txtNombres, txtApellidos, txtDniConyuge, txtNombreConyuge, txtTelefono, txtCorreo, txtIngreso}) t.setText("");
        cboEstadoCivil.setSelectedIndex(0);
        cboModalidad.setSelectedIndex(0);
        habilitarConyuge();
        txtDni.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstadoCivil;
    private javax.swing.JComboBox<String> cboModalidad;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblDniConyuge;
    private javax.swing.JLabel lblEstadoCivil;
    private javax.swing.JLabel lblIngreso;
    private javax.swing.JLabel lblModalidad;
    private javax.swing.JLabel lblNombreConyuge;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JTable tbCliente;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtDniConyuge;
    private javax.swing.JTextField txtIngreso;
    private javax.swing.JTextField txtNombreConyuge;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
