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

public class frmVentas extends javax.swing.JFrame {

    private final Sistema sis;

    public frmVentas(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cambiarProyecto();
        cargarVentas();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        cboCliente.setModel(new DefaultComboBoxModel<>(sis.clientes.obtenerClientes()));
        cboProyecto.setModel(new DefaultComboBoxModel<>(sis.proyectos.obtenerProyectos()));
        cboComprobante.setModel(new DefaultComboBoxModel<>(new String[]{Comprobante.BOLETA, Comprobante.FACTURA}));
        spnCuotas.setModel(new SpinnerNumberModel(12, 1, 24, 1));
        cboUnidad.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> l, Object v, int i, boolean s, boolean f) {
                super.getListCellRendererComponent(l, v, i, s, f);
                if (v instanceof Unidad u)
                    setText("Torre " + u.getTorre() + " · " + u.getCodigo() + " · " + u.getTipo() + " · " + u.getAreaTechada()
                            + " m² · " + Ui.money(u.calcularPrecio()) + " · " + u.getEstado());
                return this;
            }
        });
        // tabla de adicionales: la columna "Cantidad" es editable
        tbAdicional.setModel(new DefaultTableModel(new String[]{"Código", "Adicional", "Precio (S/)", "Disponible", "Cantidad"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 4; }
        });
        tbAdicional.setRowHeight(22);
        Ui.configurarTabla(tbVenta, "Contrato", "Cliente", "Unidad", "Estado", "Precio total (S/)", "Cuota inicial (S/)", "Cuotas", "Fecha", "Asesor");
        txtResumen.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }

    private void habilitarFactura() {
        boolean f = Comprobante.FACTURA.equals(cboComprobante.getSelectedItem());
        txtRuc.setEnabled(f);
        txtRazon.setEnabled(f);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCliente = new javax.swing.JLabel();
        cboCliente = new javax.swing.JComboBox<>();
        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        lblUnidad = new javax.swing.JLabel();
        cboUnidad = new javax.swing.JComboBox<>();
        lblPaquete = new javax.swing.JLabel();
        cboPaquete = new javax.swing.JComboBox<>();
        lblCopropietarios = new javax.swing.JLabel();
        txtCopropietarios = new javax.swing.JTextField();
        lblInicial = new javax.swing.JLabel();
        txtInicial = new javax.swing.JTextField();
        lblCuotas = new javax.swing.JLabel();
        spnCuotas = new javax.swing.JSpinner();
        lblComprobante = new javax.swing.JLabel();
        cboComprobante = new javax.swing.JComboBox<>();
        lblRuc = new javax.swing.JLabel();
        txtRuc = new javax.swing.JTextField();
        lblRazon = new javax.swing.JLabel();
        txtRazon = new javax.swing.JTextField();
        jScrollPane8 = new javax.swing.JScrollPane();
        tbAdicional = new javax.swing.JTable();
        jScrollPane9 = new javax.swing.JScrollPane();
        txtResumen = new javax.swing.JTextArea();
        btnResumen = new javax.swing.JButton();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane10 = new javax.swing.JScrollPane();
        tbVenta = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Separación y Registro de Ventas :.");
        setPreferredSize(new java.awt.Dimension(1060, 770));
        getContentPane().setLayout(null);

        lblCliente.setText("Cliente");


        lblProyecto.setText("Proyecto");

        cboProyecto.addActionListener(this::cboProyectoActionPerformed);

        lblUnidad.setText("Unidad");


        lblPaquete.setText("Paquete promocional");


        lblCopropietarios.setText("Copropietarios (DNI/nombres)");


        lblInicial.setText("Cuota inicial (S/)");


        lblCuotas.setText("N° cuotas directas (1-24)");


        lblComprobante.setText("Comprobante de separación");

        cboComprobante.addActionListener(this::cboComprobanteActionPerformed);

        lblRuc.setText("RUC (factura)");

        txtRuc.setEnabled(false);

        lblRazon.setText("Razón social (factura)");

        txtRazon.setEnabled(false);

        jScrollPane8.setViewportView(tbAdicional);

        tbAdicional.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        jScrollPane9.setViewportView(txtResumen);

        txtResumen.setEditable(false);

        btnResumen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png"))); // NOI18N
        btnResumen.setText("Calcular resumen");
        btnResumen.addActionListener(this::btnResumenActionPerformed);

        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/venta.png"))); // NOI18N
        btnRegistrar.setText("Registrar venta (separar)");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        jScrollPane10.setViewportView(tbVenta);

        tbVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        getContentPane().add(lblCliente);
        lblCliente.setBounds(20, 15, 140, 22);
        getContentPane().add(cboCliente);
        cboCliente.setBounds(165, 13, 330, 26);
        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(20, 49, 140, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(165, 47, 330, 26);
        getContentPane().add(lblUnidad);
        lblUnidad.setBounds(20, 83, 140, 22);
        getContentPane().add(cboUnidad);
        cboUnidad.setBounds(165, 81, 330, 26);
        getContentPane().add(lblPaquete);
        lblPaquete.setBounds(20, 117, 140, 22);
        getContentPane().add(cboPaquete);
        cboPaquete.setBounds(165, 115, 330, 26);
        getContentPane().add(lblCopropietarios);
        lblCopropietarios.setBounds(520, 15, 190, 22);
        getContentPane().add(txtCopropietarios);
        txtCopropietarios.setBounds(715, 13, 300, 26);
        getContentPane().add(lblInicial);
        lblInicial.setBounds(520, 49, 190, 22);
        getContentPane().add(txtInicial);
        txtInicial.setBounds(715, 47, 110, 26);
        getContentPane().add(lblCuotas);
        lblCuotas.setBounds(520, 83, 190, 22);
        getContentPane().add(spnCuotas);
        spnCuotas.setBounds(715, 81, 70, 26);
        getContentPane().add(lblComprobante);
        lblComprobante.setBounds(520, 117, 190, 22);
        getContentPane().add(cboComprobante);
        cboComprobante.setBounds(715, 115, 110, 26);
        getContentPane().add(lblRuc);
        lblRuc.setBounds(520, 151, 190, 22);
        getContentPane().add(txtRuc);
        txtRuc.setBounds(715, 149, 130, 26);
        getContentPane().add(lblRazon);
        lblRazon.setBounds(520, 185, 190, 22);
        getContentPane().add(txtRazon);
        txtRazon.setBounds(715, 183, 300, 26);
        getContentPane().add(jScrollPane8);
        jScrollPane8.setBounds(20, 160, 490, 255);
        getContentPane().add(jScrollPane9);
        jScrollPane9.setBounds(520, 225, 495, 190);
        getContentPane().add(btnResumen);
        btnResumen.setBounds(20, 425, 170, 32);
        getContentPane().add(btnRegistrar);
        btnRegistrar.setBounds(200, 425, 220, 32);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(430, 425, 110, 32);
        getContentPane().add(jScrollPane10);
        jScrollPane10.setBounds(20, 470, 995, 245);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void cboComprobanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboComprobanteActionPerformed
        habilitarFactura();
    }//GEN-LAST:event_cboComprobanteActionPerformed

    private void btnResumenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResumenActionPerformed
        mostrarResumen();
    }//GEN-LAST:event_btnResumenActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        registrar();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private Proyecto proyecto() { return (Proyecto) cboProyecto.getSelectedItem(); }

    private void cambiarProyecto() {
        Proyecto p = proyecto();
        cboUnidad.removeAllItems();
        cboPaquete.removeAllItems();
        cboPaquete.addItem("(sin paquete)");
        DefaultTableModel m = (DefaultTableModel) tbAdicional.getModel();
        m.setRowCount(0);
        if (p == null) return;
        for (Unidad u : sis.unidades.porProyecto(p.getCodigo())) cboUnidad.addItem(u);
        for (Paquete pq : sis.paquetes.porProyecto(p.getCodigo())) cboPaquete.addItem(pq);
        cargarAdicionales();
    }

    private void cargarAdicionales() {
        DefaultTableModel m = (DefaultTableModel) tbAdicional.getModel();
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (Adicional a : sis.adicionales.porProyecto(p.getCodigo()))
            m.addRow(new Object[]{a.getCodigo(), a.getNombre(), String.format("%,.2f", a.getPrecio()), a.getCantidad(), "0"});
    }

    private void cargarVentas() {
        DefaultTableModel m = Ui.modelo(tbVenta);
        m.setRowCount(0);
        for (Venta v : sis.ventas.obtenerVentas()) {
            Cliente c = sis.clientes.buscar(v.getDniCliente());
            m.addRow(new Object[]{v.getNroContrato(), c == null ? v.getDniCliente() : c.getNombreCompleto(), v.getCodUnidad(),
                v.getEstado(), String.format("%,.2f", v.getPrecioTotal()), String.format("%,.2f", v.getMontoInicial()),
                v.getNCuotas(), Fechas.formatear(v.getFechaRegistro()), v.getAsesor()});
        }
    }

    private Paquete paquete() {
        Object o = cboPaquete.getSelectedItem();
        return o instanceof Paquete ? (Paquete) o : null;
    }

    /** Lee las cantidades de adicionales: devuelve {String[] codigos, int[] cantidades}. */
    private Object[] leerAdicionales() {
        if (tbAdicional.isEditing()) tbAdicional.getCellEditor().stopCellEditing();
        DefaultTableModel m = (DefaultTableModel) tbAdicional.getModel();
        ArrayList<String> cods = new ArrayList<>();
        ArrayList<Integer> cants = new ArrayList<>();
        for (int i = 0; i < m.getRowCount(); i++) {
            int n;
            try {
                n = Integer.parseInt(String.valueOf(m.getValueAt(i, 4)).trim());
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("La cantidad de \"" + m.getValueAt(i, 1) + "\" no es válida.");
            }
            if (n < 0) throw new IllegalArgumentException("La cantidad de adicionales no puede ser negativa.");
            if (n > 0) { cods.add((String) m.getValueAt(i, 0)); cants.add(n); }
        }
        int[] arr = new int[cants.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = cants.get(i);
        return new Object[]{cods.toArray(new String[0]), arr};
    }

    private void mostrarResumen() {
        try {
            Cliente c = (Cliente) cboCliente.getSelectedItem();
            Unidad u = (Unidad) cboUnidad.getSelectedItem();
            if (c == null || u == null) { Ui.error(this, "Seleccione un cliente y una unidad."); return; }
            Object[] ad = leerAdicionales();
            double[] m = sis.ventas.calcularMontos(c, u, (String[]) ad[0], (int[]) ad[1], paquete());
            double pv = m[1] + m[2] + m[3];
            double igv = pv * Venta.TASA_IGV_EFECTIVA;
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("Unidad (%s)            : %,14.2f%n", u.getTipo(), m[0]));
            sb.append("  ").append(c.describirCondicion(m[0])).append("\n");
            sb.append(String.format("Unidad con condición      : %,14.2f%n", m[1]));
            sb.append(String.format("Adicionales               : %,14.2f%n", m[2]));
            sb.append(String.format("Paquete promocional       : %,14.2f%n", m[3]));
            sb.append(String.format("PRECIO DE VENTA (sin IGV) : %,14.2f%n", pv));
            sb.append(String.format("IGV (18%% s/ 50%% constr.)  : %,14.2f%n", igv));
            sb.append(String.format("PRECIO TOTAL              : %,14.2f%n%n", pv + igv));
            sb.append(String.format("Cuota inicial mínima (%.1f%%): %,13.2f%n", c.getPorcentajeInicialMinimo() * 100, pv * c.getPorcentajeInicialMinimo()));
            sb.append(String.format("Separación (se descuenta) : %,14.2f%n", Venta.MONTO_SEPARACION));
            if (!txtInicial.getText().trim().isEmpty()) {
                double ini = Ui.decimal(txtInicial, "Cuota inicial");
                int n = (Integer) spnCuotas.getValue();
                if (ini > Venta.MONTO_SEPARACION) {
                    double cuota = GestionVenta.cuotaMensualConIgv(ini, n);
                    sb.append(String.format("Cuota mensual (con IGV)    : %,14.2f%n", cuota));
                    sb.append(String.format("Tope 30%% del ingreso       : %,14.2f%n", c.getIngresoMensual() * GestionVenta.MAX_CUOTA_SOBRE_INGRESO));
                }
                sb.append(String.format("Saldo final (%s) : %,.2f%n", c.financiaBanco() ? "banco" : "contra entrega", pv - ini));
            }
            txtResumen.setText(sb.toString());
            txtResumen.setCaretPosition(0);
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void registrar() {
        try {
            sis.ventas.actualizarVencimientos();
            Cliente c = (Cliente) cboCliente.getSelectedItem();
            Unidad u = (Unidad) cboUnidad.getSelectedItem();
            double inicial = Ui.decimal(txtInicial, "Cuota inicial");
            int nCuotas = (Integer) spnCuotas.getValue();
            Object[] ad = leerAdicionales();
            String tipo = (String) cboComprobante.getSelectedItem();
            String ruc = txtRuc.getText().trim();
            String razon = txtRazon.getText().trim();
            String err = sis.ventas.validar(c, u, (String[]) ad[0], (int[]) ad[1], paquete(), inicial, nCuotas, tipo, ruc, razon);
            if (err != null) {
                Ui.error(this, "No se puede registrar la venta:\n" + err);
                cambiarProyectoManteniendoSeleccion();
                return;
            }
            Venta v = sis.ventas.registrar(c, u, sis.sesion.getUsuario(), txtCopropietarios.getText().trim(),
                    (String[]) ad[0], (int[]) ad[1], paquete(), inicial, nCuotas, tipo, ruc, razon);
            Ui.info(this, "Venta N° " + v.getNroContrato() + " registrada en estado \"" + v.getEstado() + "\".\n"
                    + "La unidad " + v.getCodUnidad() + " queda separada por " + Venta.DIAS_SEPARACION + " días (hasta el "
                    + Fechas.formatear(v.getFechaRegistro().plusDays(Venta.DIAS_SEPARACION)) + ").\n"
                    + "Se generó el cronograma de pagos (" + v.getCronograma().length + " cuotas). Registre la firma desde \"Pagos\".");
            limpiar();
            cambiarProyectoManteniendoSeleccion();
            cargarVentas();
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void cambiarProyectoManteniendoSeleccion() {
        Unidad sel = (Unidad) cboUnidad.getSelectedItem();
        String codSel = sel == null ? null : sel.getCodigo();
        cambiarProyecto();
        if (codSel != null)
            for (int i = 0; i < cboUnidad.getItemCount(); i++)
                if (cboUnidad.getItemAt(i).getCodigo().equals(codSel)) cboUnidad.setSelectedIndex(i);
    }

    private void limpiar() {
        txtCopropietarios.setText("");
        txtInicial.setText("");
        txtRuc.setText("");
        txtRazon.setText("");
        spnCuotas.setValue(12);
        cboComprobante.setSelectedIndex(0);
        txtResumen.setText("");
        cargarAdicionales();
        if (cboPaquete.getItemCount() > 0) cboPaquete.setSelectedIndex(0);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnResumen;
    private javax.swing.JComboBox<clases.Cliente> cboCliente;
    private javax.swing.JComboBox<String> cboComprobante;
    private javax.swing.JComboBox<Object> cboPaquete;
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JComboBox<clases.Unidad> cboUnidad;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblComprobante;
    private javax.swing.JLabel lblCopropietarios;
    private javax.swing.JLabel lblCuotas;
    private javax.swing.JLabel lblInicial;
    private javax.swing.JLabel lblPaquete;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblRazon;
    private javax.swing.JLabel lblRuc;
    private javax.swing.JLabel lblUnidad;
    private javax.swing.JSpinner spnCuotas;
    private javax.swing.JTable tbAdicional;
    private javax.swing.JTable tbVenta;
    private javax.swing.JTextField txtCopropietarios;
    private javax.swing.JTextField txtInicial;
    private javax.swing.JTextField txtRazon;
    private javax.swing.JTextArea txtResumen;
    private javax.swing.JTextField txtRuc;
    // End of variables declaration//GEN-END:variables
}
