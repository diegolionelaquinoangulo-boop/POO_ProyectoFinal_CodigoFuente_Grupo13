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

public class frmEntrega extends javax.swing.JFrame {

    private final Sistema sis;

    public frmEntrega(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        sis.ventas.actualizarVencimientos();
        cargarVentas();
        cargarPostventa();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbVenta, "Contrato", "Cliente", "Unidad", "Torre", "Estado venta", "Avance de la torre %", "Saldo pendiente (S/)", "Estado unidad");
        Ui.configurarTabla(tbObs, "ID", "Contrato", "Unidad", "Descripción", "Registrada", "Estado", "Cierre", "Ingeniero");
    }

    /** El ingeniero solo ve las ventas del proyecto a su cargo. */
    private boolean enAlcance(Venta v) {
        Empleado e = sis.sesion;
        return !e.getRol().equals(Usuario.INGENIERO) || e.getCodProyecto().isEmpty() || v.getCodProyecto().equals(e.getCodProyecto());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabs = new javax.swing.JTabbedPane();
        tabsPanel1 = new javax.swing.JPanel();
        jScrollPane17 = new javax.swing.JScrollPane();
        tbVenta = new javax.swing.JTable();
        btnEntregar = new javax.swing.JButton();
        btnRefrescar = new javax.swing.JButton();
        tabsPanel2 = new javax.swing.JPanel();
        lblVenta = new javax.swing.JLabel();
        cboVenta = new javax.swing.JComboBox<>();
        lblObs = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        btnRegistrarObs = new javax.swing.JButton();
        btnCerrarObs = new javax.swing.JButton();
        jScrollPane18 = new javax.swing.JScrollPane();
        tbObs = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Entrega de Unidades y Postventa :.");
        setPreferredSize(new java.awt.Dimension(980, 570));
        getContentPane().setLayout(null);


        tabsPanel1.setLayout(null);

        jScrollPane17.setViewportView(tbVenta);

        tbVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnEntregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/entrega.png"))); // NOI18N
        btnEntregar.setText("Entregar unidad");
        btnEntregar.addActionListener(this::btnEntregarActionPerformed);

        btnRefrescar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnRefrescar.setText("Actualizar");
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);

        tabsPanel2.setLayout(null);

        lblVenta.setText("Venta entregada:");


        lblObs.setText("Observación:");


        btnRegistrarObs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnRegistrarObs.setText("Registrar observación");
        btnRegistrarObs.addActionListener(this::btnRegistrarObsActionPerformed);

        btnCerrarObs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        btnCerrarObs.setText("Cerrar observación");
        btnCerrarObs.addActionListener(this::btnCerrarObsActionPerformed);

        jScrollPane18.setViewportView(tbObs);

        tbObs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        getContentPane().add(tabs);
        tabs.setBounds(10, 10, 950, 510);
        tabs.addTab("Entrega de unidades", new javax.swing.ImageIcon(getClass().getResource("/imagenes/entrega.png")), tabsPanel1); // NOI18N
        tabsPanel1.add(jScrollPane17);
        jScrollPane17.setBounds(10, 10, 920, 390);
        tabsPanel1.add(btnEntregar);
        btnEntregar.setBounds(10, 410, 170, 32);
        tabsPanel1.add(btnRefrescar);
        btnRefrescar.setBounds(190, 410, 130, 32);
        tabs.addTab("Postventa (garantía)", new javax.swing.ImageIcon(getClass().getResource("/imagenes/obra.png")), tabsPanel2); // NOI18N
        tabsPanel2.add(lblVenta);
        lblVenta.setBounds(10, 17, 110, 22);
        tabsPanel2.add(cboVenta);
        cboVenta.setBounds(125, 14, 300, 26);
        tabsPanel2.add(lblObs);
        lblObs.setBounds(440, 17, 90, 22);
        tabsPanel2.add(txtDescripcion);
        txtDescripcion.setBounds(535, 14, 390, 26);
        tabsPanel2.add(btnRegistrarObs);
        btnRegistrarObs.setBounds(10, 52, 200, 32);
        tabsPanel2.add(btnCerrarObs);
        btnCerrarObs.setBounds(220, 52, 180, 32);
        tabsPanel2.add(jScrollPane18);
        jScrollPane18.setBounds(10, 95, 920, 345);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEntregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntregarActionPerformed
        entregar();
    }//GEN-LAST:event_btnEntregarActionPerformed

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarActionPerformed
        sis.ventas.actualizarVencimientos();
        cargarVentas();
    }//GEN-LAST:event_btnRefrescarActionPerformed

    private void btnRegistrarObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarObsActionPerformed
        registrarObs();
    }//GEN-LAST:event_btnRegistrarObsActionPerformed

    private void btnCerrarObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarObsActionPerformed
        cerrarObs();
    }//GEN-LAST:event_btnCerrarObsActionPerformed

    private void cargarVentas() {
        var m = Ui.modelo(tbVenta);
        m.setRowCount(0);
        for (Venta v : sis.ventas.obtenerVentas()) {
            if (!enAlcance(v) || v.getEstado().equals(Venta.DESISTIDA)) continue;
            Cliente c = sis.clientes.buscar(v.getDniCliente());
            Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
            double av = u == null ? 0 : sis.avances.ponderadoTorre(v.getCodProyecto(), u.getTorre());
            m.addRow(new Object[]{v.getNroContrato(), c == null ? v.getDniCliente() : c.getNombreCompleto(), v.getCodUnidad(),
                u == null ? "" : u.getTorre(), v.getEstado(), String.format("%.1f", av),
                String.format("%,.2f", sis.ventas.saldoPendiente(v)), u == null ? "" : u.getEstado()});
        }
    }

    private void entregar() {
        int f = tbVenta.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione una venta de la tabla."); return; }
        Venta v = sis.ventas.buscar((Integer) tbVenta.getValueAt(f, 0));
        String err = sis.ventas.validarEntrega(v);
        if (err != null) { Ui.error(this, "No se puede entregar la unidad:\n" + err); return; }
        if (!Ui.confirmar(this, "¿Entregar la unidad " + v.getCodUnidad() + " del contrato N° " + v.getNroContrato() + "?")) return;
        sis.ventas.entregar(v);
        Ui.info(this, "Unidad entregada. La venta pasó a \"Entregada\" y ya no puede modificarse.");
        cargarVentas();
        cargarPostventa();
    }

    private void cargarPostventa() {
        cboVenta.removeAllItems();
        for (Venta v : sis.ventas.obtenerVentas())
            if (enAlcance(v) && v.getEstado().equals(Venta.ENTREGADA)) cboVenta.addItem(v);
        var m = Ui.modelo(tbObs);
        m.setRowCount(0);
        for (Observacion o : sis.observaciones.obtenerObservaciones()) {
            Venta v = sis.ventas.buscar(o.getNroContrato());
            if (v == null || !enAlcance(v)) continue;
            m.addRow(new Object[]{o.getId(), o.getNroContrato(), v.getCodUnidad(), o.getDescripcion(),
                Fechas.formatear(o.getFechaRegistro()), o.isCerrada() ? "Cerrada" : "Abierta", Fechas.formatear(o.getFechaCierre()),
                o.getIngeniero()});
        }
    }

    private void registrarObs() {
        Venta v = (Venta) cboVenta.getSelectedItem();
        if (v == null) { Ui.error(this, "Solo se registran observaciones de unidades ya entregadas."); return; }
        String d = txtDescripcion.getText().trim();
        if (d.isEmpty()) { Ui.error(this, "Ingrese la descripción de la observación."); return; }
        sis.observaciones.registrar(v.getNroContrato(), d, sis.sesion.getUsuario(), sis.getHoy());
        txtDescripcion.setText("");
        cargarPostventa();
    }

    private void cerrarObs() {
        int f = tbObs.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione una observación de la tabla."); return; }
        Observacion o = sis.observaciones.buscar((Integer) tbObs.getValueAt(f, 0));
        if (o.isCerrada()) { Ui.error(this, "La observación ya está cerrada."); return; }
        o.cerrar(sis.getHoy());
        cargarPostventa();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarObs;
    private javax.swing.JButton btnEntregar;
    private javax.swing.JButton btnRefrescar;
    private javax.swing.JButton btnRegistrarObs;
    private javax.swing.JComboBox<clases.Venta> cboVenta;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JLabel lblObs;
    private javax.swing.JLabel lblVenta;
    private javax.swing.JTabbedPane tabs;
    private javax.swing.JPanel tabsPanel1;
    private javax.swing.JPanel tabsPanel2;
    private javax.swing.JTable tbObs;
    private javax.swing.JTable tbVenta;
    private javax.swing.JTextField txtDescripcion;
    // End of variables declaration//GEN-END:variables
}
