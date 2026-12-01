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

public class frmPagos extends javax.swing.JFrame {

    private final Sistema sis;
    private final DefaultListModel<String> modeloHistorial = new DefaultListModel<>();

    public frmPagos(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        sis.ventas.actualizarVencimientos();
        cargarVentas();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbVenta, "Contrato", "Cliente", "Unidad", "Estado", "Precio total (S/)", "Saldo pendiente (S/)");
        Ui.configurarTabla(tbCronograma, "N°", "Tipo", "Vencimiento", "Monto neto", "IGV", "Mora", "Total a pagar", "Días atraso", "Estado");
        Ui.configurarTabla(tbComprobante, "N° comprobante", "Tipo", "Fecha", "Concepto", "Subtotal", "IGV", "Mora", "Total");
        lstHistorial.setModel(modeloHistorial);
        txtEstadoCuenta.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane11 = new javax.swing.JScrollPane();
        tbVenta = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();
        tabs = new javax.swing.JTabbedPane();
        tabsPanel1 = new javax.swing.JPanel();
        jScrollPane12 = new javax.swing.JScrollPane();
        tbCronograma = new javax.swing.JTable();
        btnPagar = new javax.swing.JButton();
        btnDesembolso = new javax.swing.JButton();
        tabsPanel2 = new javax.swing.JPanel();
        jScrollPane13 = new javax.swing.JScrollPane();
        txtEstadoCuenta = new javax.swing.JTextArea();
        tabsPanel3 = new javax.swing.JPanel();
        jScrollPane14 = new javax.swing.JScrollPane();
        lstHistorial = new javax.swing.JList<>();
        tabsPanel4 = new javax.swing.JPanel();
        jScrollPane15 = new javax.swing.JScrollPane();
        tbComprobante = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Pagos, Cronograma y Estado de Cuenta :.");
        setPreferredSize(new java.awt.Dimension(1000, 700));
        getContentPane().setLayout(null);

        jScrollPane11.setViewportView(tbVenta);

        tbVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbVentaMouseClicked(evt);
            }
        });
        tbVenta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbVentaKeyReleased(evt);
            }
        });

        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnActualizar.setText("Actualizar vencimientos");
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        lblInfo.setText("Fecha del sistema:");


        tabsPanel1.setLayout(null);

        jScrollPane12.setViewportView(tbCronograma);

        tbCronograma.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnPagar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png"))); // NOI18N
        btnPagar.setText("Registrar pago");
        btnPagar.addActionListener(this::btnPagarActionPerformed);

        btnDesembolso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/entrega.png"))); // NOI18N
        btnDesembolso.setText("Registrar desembolso del banco");
        btnDesembolso.addActionListener(this::btnDesembolsoActionPerformed);

        tabsPanel2.setLayout(null);

        jScrollPane13.setViewportView(txtEstadoCuenta);

        txtEstadoCuenta.setEditable(false);

        tabsPanel3.setLayout(null);

        jScrollPane14.setViewportView(lstHistorial);


        tabsPanel4.setLayout(null);

        jScrollPane15.setViewportView(tbComprobante);

        tbComprobante.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        getContentPane().add(jScrollPane11);
        jScrollPane11.setBounds(15, 10, 960, 150);
        getContentPane().add(btnActualizar);
        btnActualizar.setBounds(15, 168, 210, 30);
        getContentPane().add(lblInfo);
        lblInfo.setBounds(240, 172, 400, 22);
        getContentPane().add(tabs);
        tabs.setBounds(15, 205, 960, 440);
        tabs.addTab("Cronograma de pagos", new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png")), tabsPanel1); // NOI18N
        tabsPanel1.add(jScrollPane12);
        jScrollPane12.setBounds(10, 10, 925, 330);
        tabsPanel1.add(btnPagar);
        btnPagar.setBounds(10, 350, 160, 32);
        tabsPanel1.add(btnDesembolso);
        btnDesembolso.setBounds(180, 350, 260, 32);
        tabs.addTab("Estado de cuenta", new javax.swing.ImageIcon(getClass().getResource("/imagenes/archivo.png")), tabsPanel2); // NOI18N
        tabsPanel2.add(jScrollPane13);
        jScrollPane13.setBounds(10, 10, 925, 385);
        tabs.addTab("Historial de cambios", new javax.swing.ImageIcon(getClass().getResource("/imagenes/reloj.png")), tabsPanel3); // NOI18N
        tabsPanel3.add(jScrollPane14);
        jScrollPane14.setBounds(10, 10, 925, 385);
        tabs.addTab("Comprobantes", new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png")), tabsPanel4); // NOI18N
        tabsPanel4.add(jScrollPane15);
        jScrollPane15.setBounds(10, 10, 925, 385);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tbVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVentaMouseClicked
        cargarDetalle();
    }//GEN-LAST:event_tbVentaMouseClicked

    private void tbVentaKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbVentaKeyReleased
        cargarDetalle();
    }//GEN-LAST:event_tbVentaKeyReleased

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        sis.ventas.actualizarVencimientos();
        cargarVentas();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagarActionPerformed
        pagar(false);
    }//GEN-LAST:event_btnPagarActionPerformed

    private void btnDesembolsoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesembolsoActionPerformed
        pagar(true);
    }//GEN-LAST:event_btnDesembolsoActionPerformed

    private void cargarVentas() {
        int sel = tbVenta.getSelectedRow();
        int nroSel = sel >= 0 ? (Integer) tbVenta.getValueAt(sel, 0) : -1;
        var m = Ui.modelo(tbVenta);
        m.setRowCount(0);
        int filaSel = -1, i = 0;
        for (Venta v : sis.ventas.obtenerVentas()) {
            Cliente c = sis.clientes.buscar(v.getDniCliente());
            m.addRow(new Object[]{v.getNroContrato(), c == null ? v.getDniCliente() : c.getNombreCompleto(), v.getCodUnidad(),
                v.getEstado(), String.format("%,.2f", v.getPrecioTotal()), String.format("%,.2f", sis.ventas.saldoPendiente(v))});
            if (v.getNroContrato() == nroSel) filaSel = i;
            i++;
        }
        lblInfo.setText("Fecha del sistema: " + Fechas.formatear(sis.getHoy()));
        if (filaSel >= 0) tbVenta.setRowSelectionInterval(filaSel, filaSel);
        else cargarDetalle();
    }

    private Venta ventaSeleccionada() {
        int f = tbVenta.getSelectedRow();
        return f < 0 ? null : sis.ventas.buscar((Integer) tbVenta.getValueAt(f, 0));
    }

    private void cargarDetalle() {
        var mc = Ui.modelo(tbCronograma);
        mc.setRowCount(0);
        modeloHistorial.clear();
        var mp = Ui.modelo(tbComprobante);
        mp.setRowCount(0);
        txtEstadoCuenta.setText("");
        Venta v = ventaSeleccionada();
        if (v == null) return;
        for (Cuota c : v.getCronograma()) {
            double[] imp = sis.ventas.importesCuota(c);
            String estado = c.isPagada() ? "Pagada (" + Fechas.formatear(c.getFechaPago()) + ")"
                    : c.estaVencida(sis.getHoy()) ? "VENCIDA" : "Pendiente";
            mc.addRow(new Object[]{c.getNro(), c.getTipo(), Fechas.formatear(c.getVencimiento()), String.format("%,.2f", imp[0]),
                String.format("%,.2f", imp[1]), c.isPagada() ? "-" : String.format("%,.2f", imp[2]),
                c.isPagada() ? "-" : String.format("%,.2f", imp[3]), c.diasAtraso(sis.getHoy()), estado});
        }
        for (String h : v.getHistorial()) modeloHistorial.addElement(h);
        for (Comprobante c : sis.comprobantes.porVenta(v.getNroContrato()))
            mp.addRow(new Object[]{c.getNumero(), c.getTipo(), Fechas.formatear(c.getFecha()), c.getConcepto(),
                String.format("%,.2f", c.getSubtotal()), String.format("%,.2f", c.getIgv()), String.format("%,.2f", c.getMora()),
                String.format("%,.2f", c.getTotal())});
        txtEstadoCuenta.setText(sis.ventas.estadoCuenta(v));
        txtEstadoCuenta.setCaretPosition(0);
    }

    /** Pide el tipo de comprobante; devuelve {tipo, ruc, razon} o null si se cancela. */
    private String[] pedirComprobante() {
        JComboBox<String> cbo = new JComboBox<>(new String[]{Comprobante.BOLETA, Comprobante.FACTURA});
        JTextField ruc = new JTextField(11);
        JTextField razon = new JTextField(20);
        JPanel p = Ui.formulario(new String[]{"Comprobante", "RUC (solo factura)", "Razón social (solo factura)"},
                new JComponent[]{cbo, ruc, razon});
        int r = JOptionPane.showConfirmDialog(this, p, "Comprobante de pago", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.OK_OPTION) return null;
        return new String[]{(String) cbo.getSelectedItem(), ruc.getText().trim(), razon.getText().trim()};
    }

    private void pagar(boolean desembolso) {
        Venta v = ventaSeleccionada();
        if (v == null) { Ui.error(this, "Seleccione una venta."); return; }
        int idx = tbCronograma.getSelectedRow();
        if (idx < 0) { Ui.error(this, "Seleccione la cuota del cronograma a " + (desembolso ? "desembolsar." : "pagar.")); return; }
        String[] comp = pedirComprobante();
        if (comp == null) return;
        String err = sis.ventas.validarCobro(v, idx, desembolso, comp[0], comp[1], comp[2]);
        if (err != null) { Ui.error(this, err); cargarVentas(); return; }
        double[] imp = sis.ventas.importesCuota(v.getCronograma()[idx]);
        if (!Ui.confirmar(this, String.format("%s de S/ %,.2f (monto S/ %,.2f + IGV S/ %,.2f + mora S/ %,.2f).\n¿Confirmar?",
                desembolso ? "Desembolso del banco" : "Pago", imp[3], imp[0], imp[1], imp[2]))) return;
        boolean eraSeparada = v.getEstado().equals(Venta.SEPARADA);
        Comprobante c = sis.ventas.cobrar(v, idx, desembolso, comp[0], comp[1], comp[2]);
        String msg = c.getTipo() + " " + c.getNumero() + " emitida por S/ " + String.format("%,.2f", c.getTotal()) + ".";
        if (eraSeparada && v.getEstado().equals(Venta.FIRMADA))
            msg += "\nContrato firmado: la venta pasó a \"Contrato Firmado\" y la unidad a \"Vendida\".";
        Ui.info(this, msg);
        cargarVentas();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnDesembolso;
    private javax.swing.JButton btnPagar;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JList<String> lstHistorial;
    private javax.swing.JTabbedPane tabs;
    private javax.swing.JPanel tabsPanel1;
    private javax.swing.JPanel tabsPanel2;
    private javax.swing.JPanel tabsPanel3;
    private javax.swing.JPanel tabsPanel4;
    private javax.swing.JTable tbComprobante;
    private javax.swing.JTable tbCronograma;
    private javax.swing.JTable tbVenta;
    private javax.swing.JTextArea txtEstadoCuenta;
    // End of variables declaration//GEN-END:variables
}
