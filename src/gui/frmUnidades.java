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

public class frmUnidades extends javax.swing.JFrame {

    private final Sistema sis;
    private boolean cargando = false;

    public frmUnidades(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cambiarProyecto();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbUnidad, "Código", "Torre", "Piso", "Tipo", "Techada", "Libre", "Dorm.", "Vista", "Precio m²", "Estado", "Precio calculado");
        cboProyecto.setModel(new DefaultComboBoxModel<>(sis.proyectos.obtenerProyectos()));
        cboTipo.setModel(new DefaultComboBoxModel<>(Unidad.TIPOS));
        cboVista.setModel(new DefaultComboBoxModel<>(Unidad.VISTAS));
        cboEstado.setModel(new DefaultComboBoxModel<>(Unidad.ESTADOS));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblTorre = new javax.swing.JLabel();
        cboTorre = new javax.swing.JComboBox<>();
        lblPiso = new javax.swing.JLabel();
        txtPiso = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cboTipo = new javax.swing.JComboBox<>();
        lblTechada = new javax.swing.JLabel();
        txtTechada = new javax.swing.JTextField();
        lblLibre = new javax.swing.JLabel();
        txtLibre = new javax.swing.JTextField();
        lblDormitorios = new javax.swing.JLabel();
        txtDormitorios = new javax.swing.JTextField();
        lblVista = new javax.swing.JLabel();
        cboVista = new javax.swing.JComboBox<>();
        lblPrecioM2 = new javax.swing.JLabel();
        txtPrecioM2 = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cboEstado = new javax.swing.JComboBox<>();
        lblPrecio = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCalcular = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbUnidad = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Unidades Inmobiliarias :.");
        setPreferredSize(new java.awt.Dimension(1010, 620));
        getContentPane().setLayout(null);

        lblProyecto.setText("Proyecto");

        cboProyecto.addActionListener(this::cboProyectoActionPerformed);

        lblCodigo.setText("Código");


        lblTorre.setText("Torre");


        lblPiso.setText("Piso");


        lblTipo.setText("Tipo");


        lblTechada.setText("Área techada (m²)");


        lblLibre.setText("Área libre (m²)");


        lblDormitorios.setText("Dormitorios");


        lblVista.setText("Vista");


        lblPrecioM2.setText("Precio base por m²");


        lblEstado.setText("Estado");

        cboEstado.setEnabled(false);

        lblPrecio.setText("Precio calculado: -");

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

        btnCalcular.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png"))); // NOI18N
        btnCalcular.setText("Calcular precio");
        btnCalcular.addActionListener(this::btnCalcularActionPerformed);

        jScrollPane3.setViewportView(tbUnidad);

        tbUnidad.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbUnidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbUnidadMouseClicked(evt);
            }
        });
        tbUnidad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbUnidadKeyReleased(evt);
            }
        });

        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(20, 20, 110, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(135, 18, 230, 26);
        getContentPane().add(lblCodigo);
        lblCodigo.setBounds(20, 54, 110, 22);
        getContentPane().add(txtCodigo);
        txtCodigo.setBounds(135, 52, 100, 26);
        getContentPane().add(lblTorre);
        lblTorre.setBounds(20, 88, 110, 22);
        getContentPane().add(cboTorre);
        cboTorre.setBounds(135, 86, 100, 26);
        getContentPane().add(lblPiso);
        lblPiso.setBounds(20, 122, 110, 22);
        getContentPane().add(txtPiso);
        txtPiso.setBounds(135, 120, 100, 26);
        getContentPane().add(lblTipo);
        lblTipo.setBounds(20, 156, 110, 22);
        getContentPane().add(cboTipo);
        cboTipo.setBounds(135, 154, 140, 26);
        getContentPane().add(lblTechada);
        lblTechada.setBounds(390, 20, 150, 22);
        getContentPane().add(txtTechada);
        txtTechada.setBounds(545, 18, 100, 26);
        getContentPane().add(lblLibre);
        lblLibre.setBounds(390, 54, 150, 22);
        getContentPane().add(txtLibre);
        txtLibre.setBounds(545, 52, 100, 26);
        getContentPane().add(lblDormitorios);
        lblDormitorios.setBounds(390, 88, 150, 22);
        getContentPane().add(txtDormitorios);
        txtDormitorios.setBounds(545, 86, 100, 26);
        getContentPane().add(lblVista);
        lblVista.setBounds(390, 122, 150, 22);
        getContentPane().add(cboVista);
        cboVista.setBounds(545, 120, 120, 26);
        getContentPane().add(lblPrecioM2);
        lblPrecioM2.setBounds(390, 156, 150, 22);
        getContentPane().add(txtPrecioM2);
        txtPrecioM2.setBounds(545, 154, 100, 26);
        getContentPane().add(lblEstado);
        lblEstado.setBounds(710, 20, 60, 22);
        getContentPane().add(cboEstado);
        cboEstado.setBounds(775, 18, 120, 26);
        getContentPane().add(lblPrecio);
        lblPrecio.setBounds(710, 60, 260, 22);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(20, 200, 125, 32);
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(155, 200, 130, 32);
        getContentPane().add(btnEliminar);
        btnEliminar.setBounds(295, 200, 120, 32);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(425, 200, 110, 32);
        getContentPane().add(btnCalcular);
        btnCalcular.setBounds(545, 200, 160, 32);
        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(20, 245, 960, 325);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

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

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed
        calcular();
    }//GEN-LAST:event_btnCalcularActionPerformed

    private void tbUnidadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbUnidadMouseClicked
        seleccionar();
    }//GEN-LAST:event_tbUnidadMouseClicked

    private void tbUnidadKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbUnidadKeyReleased
        seleccionar();
    }//GEN-LAST:event_tbUnidadKeyReleased

    private Proyecto proyecto() { return (Proyecto) cboProyecto.getSelectedItem(); }

    private void cambiarProyecto() {
        Proyecto p = proyecto();
        cboTorre.removeAllItems();
        if (p != null) for (int t = 1; t <= p.getTorres(); t++) cboTorre.addItem(Proyecto.nombreTorre(t));
        cargarTabla();
        limpiar();
    }

    private void cargarTabla() {
        var m = Ui.modelo(tbUnidad);
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (Unidad u : sis.unidades.porProyecto(p.getCodigo()))
            m.addRow(new Object[]{u.getCodigo(), u.getTorre(), u.getPiso(), u.getTipo(), u.getAreaTechada(), u.getAreaLibre(),
                u.getDormitorios(), u.getVista(), u.getPrecioM2(), u.getEstado(), String.format("%,.2f", u.calcularPrecio())});
    }

    private Unidad leer(String estado) {
        Proyecto p = proyecto();
        if (p == null) throw new IllegalArgumentException("Seleccione un proyecto.");
        String codigo = Ui.texto(txtCodigo, "Código").toUpperCase();
        int piso = Ui.entero(txtPiso, "Piso");
        if (piso < 1 || piso > p.getPisos()) throw new IllegalArgumentException("El piso debe estar entre 1 y " + p.getPisos() + ".");
        double techada = Ui.decimal(txtTechada, "Área techada");
        if (techada <= 0) throw new IllegalArgumentException("El área techada debe ser mayor a 0.");
        double libre = Ui.decimal(txtLibre, "Área libre");
        int dorm = Ui.entero(txtDormitorios, "Dormitorios");
        double m2 = Ui.decimal(txtPrecioM2, "Precio base por m²");
        if (m2 <= 0) throw new IllegalArgumentException("El precio por m² debe ser mayor a 0.");
        return Unidad.crear((String) cboTipo.getSelectedItem(), codigo, p.getCodigo(), (String) cboTorre.getSelectedItem(),
                piso, techada, libre, dorm, (String) cboVista.getSelectedItem(), m2, estado);
    }

    private void calcular() {
        try {
            lblPrecio.setText("Precio calculado: " + Ui.money(leer(Unidad.DISPONIBLE).calcularPrecio()));
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void registrar() {
        try {
            String err = sis.unidades.registrar(leer(Unidad.DISPONIBLE));
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            limpiar();
            Ui.info(this, "Unidad registrada correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            Unidad actual = sis.unidades.buscar(proyecto().getCodigo(), txtCodigo.getText().trim());
            if (actual == null) { Ui.error(this, "Seleccione la unidad a modificar en la tabla."); return; }
            if (sis.ventas.tieneVentasUnidad(actual.getCodProyecto(), actual.getCodigo())) {
                Ui.error(this, "La unidad tiene ventas asociadas y su precio/tipo ya no puede modificarse.");
                return;
            }
            String err = sis.unidades.reemplazar(leer(actual.getEstado()));
            if (err != null) { Ui.error(this, err); return; }
            cargarTabla();
            Ui.info(this, "Unidad actualizada correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void eliminar() {
        int f = tbUnidad.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione una unidad de la tabla."); return; }
        String cod = (String) tbUnidad.getValueAt(f, 0);
        String proy = proyecto().getCodigo();
        if (sis.ventas.tieneVentasUnidad(proy, cod)) {
            Ui.error(this, "No se puede eliminar la unidad " + cod + " porque tiene ventas asociadas.");
            return;
        }
        if (!Ui.confirmar(this, "¿Eliminar la unidad " + cod + "?")) return;
        sis.unidades.eliminar(proy, cod);
        cargarTabla();
        limpiar();
    }

    private void seleccionar() {
        if (cargando) return;
        int f = tbUnidad.getSelectedRow();
        if (f < 0) return;
        Unidad u = sis.unidades.buscar(proyecto().getCodigo(), (String) tbUnidad.getValueAt(f, 0));
        if (u == null) return;
        txtCodigo.setText(u.getCodigo());
        txtCodigo.setEnabled(false);
        cboTorre.setSelectedItem(u.getTorre());
        txtPiso.setText(String.valueOf(u.getPiso()));
        cboTipo.setSelectedItem(u.getTipo());
        txtTechada.setText(String.valueOf(u.getAreaTechada()));
        txtLibre.setText(String.valueOf(u.getAreaLibre()));
        txtDormitorios.setText(String.valueOf(u.getDormitorios()));
        cboVista.setSelectedItem(u.getVista());
        txtPrecioM2.setText(String.valueOf(u.getPrecioM2()));
        cboEstado.setSelectedItem(u.getEstado());
        lblPrecio.setText("Precio calculado: " + Ui.money(u.calcularPrecio()));
    }

    private void limpiar() {
        cargando = true;
        tbUnidad.clearSelection();
        cargando = false;
        txtCodigo.setEnabled(true);
        for (JTextField t : new JTextField[]{txtCodigo, txtPiso, txtTechada, txtLibre, txtDormitorios, txtPrecioM2}) t.setText("");
        cboEstado.setSelectedItem(Unidad.DISPONIBLE);
        lblPrecio.setText("Precio calculado: -");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<String> cboEstado;
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboTipo;
    private javax.swing.JComboBox<String> cboTorre;
    private javax.swing.JComboBox<String> cboVista;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblDormitorios;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblLibre;
    private javax.swing.JLabel lblPiso;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblPrecioM2;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblTechada;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTorre;
    private javax.swing.JLabel lblVista;
    private javax.swing.JTable tbUnidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDormitorios;
    private javax.swing.JTextField txtLibre;
    private javax.swing.JTextField txtPiso;
    private javax.swing.JTextField txtPrecioM2;
    private javax.swing.JTextField txtTechada;
    // End of variables declaration//GEN-END:variables
}
