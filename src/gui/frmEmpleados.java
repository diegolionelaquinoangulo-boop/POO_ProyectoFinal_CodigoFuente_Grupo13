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

public class frmEmpleados extends javax.swing.JFrame {

    private final Sistema sis;

    public frmEmpleados(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        habilitarIngeniero();
        cargarTabla();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbEmpleado, "DNI", "Nombres", "Apellidos", "Usuario", "Rol", "CIP", "Proyecto");
        cboRol.setModel(new DefaultComboBoxModel<>(Usuario.ROLES));
        cboProyecto.setModel(new DefaultComboBoxModel<>(sis.proyectos.obtenerProyectos()));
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
        lblRol = new javax.swing.JLabel();
        cboRol = new javax.swing.JComboBox<>();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblClave = new javax.swing.JLabel();
        txtClave = new javax.swing.JPasswordField();
        lblCip = new javax.swing.JLabel();
        txtCip = new javax.swing.JTextField();
        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbEmpleado = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Empleados :.");
        setPreferredSize(new java.awt.Dimension(860, 570));
        getContentPane().setLayout(null);

        lblDni.setText("DNI");


        lblNombres.setText("Nombres");


        lblApellidos.setText("Apellidos");


        lblRol.setText("Rol");

        cboRol.addActionListener(this::cboRolActionPerformed);

        lblUsuario.setText("Usuario");


        lblClave.setText("Contraseña");


        lblCip.setText("CIP (ingeniero)");


        lblProyecto.setText("Proyecto a cargo");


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

        jScrollPane1.setViewportView(tbEmpleado);

        tbEmpleado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbEmpleadoMouseClicked(evt);
            }
        });
        tbEmpleado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbEmpleadoKeyReleased(evt);
            }
        });

        getContentPane().add(lblDni);
        lblDni.setBounds(20, 20, 110, 22);
        getContentPane().add(txtDni);
        txtDni.setBounds(135, 18, 150, 26);
        getContentPane().add(lblNombres);
        lblNombres.setBounds(20, 54, 110, 22);
        getContentPane().add(txtNombres);
        txtNombres.setBounds(135, 52, 190, 26);
        getContentPane().add(lblApellidos);
        lblApellidos.setBounds(20, 88, 110, 22);
        getContentPane().add(txtApellidos);
        txtApellidos.setBounds(135, 86, 190, 26);
        getContentPane().add(lblRol);
        lblRol.setBounds(20, 122, 110, 22);
        getContentPane().add(cboRol);
        cboRol.setBounds(135, 120, 190, 26);
        getContentPane().add(lblUsuario);
        lblUsuario.setBounds(350, 20, 130, 22);
        getContentPane().add(txtUsuario);
        txtUsuario.setBounds(485, 18, 180, 26);
        getContentPane().add(lblClave);
        lblClave.setBounds(350, 54, 130, 22);
        getContentPane().add(txtClave);
        txtClave.setBounds(485, 52, 180, 26);
        getContentPane().add(lblCip);
        lblCip.setBounds(350, 88, 130, 22);
        getContentPane().add(txtCip);
        txtCip.setBounds(485, 86, 180, 26);
        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(350, 122, 130, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(485, 120, 300, 26);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(20, 168, 125, 32);
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(155, 168, 130, 32);
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(295, 168, 120, 32);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(425, 168, 110, 32);
        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 215, 810, 295);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboRolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboRolActionPerformed
        habilitarIngeniero();
    }//GEN-LAST:event_cboRolActionPerformed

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

    private void tbEmpleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbEmpleadoMouseClicked
        seleccionar();
    }//GEN-LAST:event_tbEmpleadoMouseClicked

    private void tbEmpleadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbEmpleadoKeyReleased
        seleccionar();
    }//GEN-LAST:event_tbEmpleadoKeyReleased

    private void habilitarIngeniero() {
        boolean ing = Usuario.INGENIERO.equals(cboRol.getSelectedItem());
        txtCip.setEnabled(ing);
        cboProyecto.setEnabled(ing);
        if (!ing) txtCip.setText("");
    }

    private void cargarTabla() {
        var m = Ui.modelo(tbEmpleado);
        m.setRowCount(0);
        for (Empleado e : sis.empleados.obtenerEmpleados())
            m.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol(), e.getCip(), e.getCodProyecto()});
    }

    private Empleado leer() {
        String dni = Ui.soloDigitos(txtDni, "DNI", 8);
        String nombres = Ui.texto(txtNombres, "Nombres");
        String apellidos = Ui.texto(txtApellidos, "Apellidos");
        String usuario = Ui.texto(txtUsuario, "Usuario");
        String clave = new String(txtClave.getPassword()).trim();
        if (clave.isEmpty()) throw new IllegalArgumentException("El campo \"Contraseña\" es obligatorio.");
        String rol = (String) cboRol.getSelectedItem();
        String cip = "", proy = "";
        if (rol.equals(Usuario.INGENIERO)) {
            cip = Ui.texto(txtCip, "CIP");
            Proyecto p = (Proyecto) cboProyecto.getSelectedItem();
            if (p == null) throw new IllegalArgumentException("Seleccione el proyecto a cargo del ingeniero.");
            proy = p.getCodigo();
        }
        return new Empleado(dni, nombres, apellidos, usuario, clave, rol, cip, proy);
    }

    private void registrar() {
        try {
            String err = sis.empleados.registrar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            limpiar();
            Ui.info(this, "Empleado registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            String err = sis.empleados.actualizar(leer());
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            Ui.info(this, "Empleado actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        int fila = tbEmpleado.getSelectedRow();
        if (fila < 0) { Ui.error(this, "Seleccione un empleado de la tabla."); return; }
        String dni = (String) tbEmpleado.getValueAt(fila, 0);
        if (!Ui.confirmar(this, "¿Eliminar al empleado con DNI " + dni + "?")) return;
        String err = sis.empleados.eliminar(dni, sis.sesion);
        if (err != null) { Ui.error(this, err); return; }
        cargarTabla();
        limpiar();
    }

    private void seleccionar() {
        int f = tbEmpleado.getSelectedRow();
        if (f < 0) return;
        Empleado e = sis.empleados.buscarPorDni((String) tbEmpleado.getValueAt(f, 0));
        if (e == null) return;
        txtDni.setText(e.getDni());
        txtDni.setEnabled(false);
        txtNombres.setText(e.getNombres());
        txtApellidos.setText(e.getApellidos());
        txtUsuario.setText(e.getUsuario());
        txtClave.setText(e.getClave());
        cboRol.setSelectedItem(e.getRol());
        txtCip.setText(e.getCip());
        for (int i = 0; i < cboProyecto.getItemCount(); i++)
            if (cboProyecto.getItemAt(i).getCodigo().equals(e.getCodProyecto())) cboProyecto.setSelectedIndex(i);
        habilitarIngeniero();
        txtCip.setText(e.getCip());
    }

    private void limpiar() {
        tbEmpleado.clearSelection();
        txtDni.setEnabled(true);
        txtDni.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtUsuario.setText("");
        txtClave.setText("");
        txtCip.setText("");
        cboRol.setSelectedIndex(0);
        txtDni.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboRol;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblApellidos;
    private javax.swing.JLabel lblCip;
    private javax.swing.JLabel lblClave;
    private javax.swing.JLabel lblDni;
    private javax.swing.JLabel lblNombres;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblRol;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JTable tbEmpleado;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtCip;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
