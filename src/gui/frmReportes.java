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

public class frmReportes extends javax.swing.JFrame {

    private final Sistema sis;

    public frmReportes(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        sis.ventas.actualizarVencimientos();
        generarTodo();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        Ui.configurarTabla(tbInventario, "Proyecto", "Torre", "Total", "Disponibles", "Separadas", "Vendidas", "Entregadas", "% vendido");
        Ui.configurarTabla(tbAsesores, "Asesor inmobiliario", "Ventas cerradas", "Monto vendido (S/)");
        Ui.configurarTabla(tbIngenieros, "Ingeniero residente", "Proyecto", "Registros de avance", "Avance ponderado del proyecto %");
        Ui.configurarTabla(tbMorosa, "Contrato", "Cliente", "DNI", "Cuotas vencidas", "Monto adeudado (S/)", "Mora (S/)", "Días de atraso", "Estado venta");
        Ui.configurarTabla(tbIngresos, "Proyecto", "Unidades (S/)", "Adicionales (S/)", "Paquetes (S/)", "Intereses moratorios (S/)", "IGV (S/)", "Total (S/)");
        txtDesde.setText(Fechas.formatear(sis.getHoy().minusMonths(1)));
        txtHasta.setText(Fechas.formatear(sis.getHoy()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabs = new javax.swing.JTabbedPane();
        tabsPanel1 = new javax.swing.JPanel();
        jScrollPane20 = new javax.swing.JScrollPane();
        tbInventario = new javax.swing.JTable();
        btnActInventario = new javax.swing.JButton();
        tabsPanel2 = new javax.swing.JPanel();
        jScrollPane21 = new javax.swing.JScrollPane();
        tbAsesores = new javax.swing.JTable();
        jScrollPane22 = new javax.swing.JScrollPane();
        tbIngenieros = new javax.swing.JTable();
        btnActProductividad = new javax.swing.JButton();
        tabsPanel3 = new javax.swing.JPanel();
        jScrollPane23 = new javax.swing.JScrollPane();
        tbMorosa = new javax.swing.JTable();
        btnActMorosa = new javax.swing.JButton();
        tabsPanel4 = new javax.swing.JPanel();
        lblDesde = new javax.swing.JLabel();
        txtDesde = new javax.swing.JTextField();
        lblHasta = new javax.swing.JLabel();
        txtHasta = new javax.swing.JTextField();
        btnGenerar = new javax.swing.JButton();
        jScrollPane24 = new javax.swing.JScrollPane();
        tbIngresos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Reportes Gerenciales :.");
        setPreferredSize(new java.awt.Dimension(900, 610));
        getContentPane().setLayout(null);


        tabsPanel1.setLayout(null);

        jScrollPane20.setViewportView(tbInventario);

        tbInventario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnActInventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnActInventario.setText("Actualizar");
        btnActInventario.addActionListener(this::btnActInventarioActionPerformed);

        tabsPanel2.setLayout(null);

        jScrollPane21.setViewportView(tbAsesores);

        tbAsesores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        jScrollPane22.setViewportView(tbIngenieros);

        tbIngenieros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnActProductividad.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnActProductividad.setText("Actualizar");
        btnActProductividad.addActionListener(this::btnActProductividadActionPerformed);

        tabsPanel3.setLayout(null);

        jScrollPane23.setViewportView(tbMorosa);

        tbMorosa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnActMorosa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnActMorosa.setText("Actualizar");
        btnActMorosa.addActionListener(this::btnActMorosaActionPerformed);

        tabsPanel4.setLayout(null);

        lblDesde.setText("Desde (dd/MM/aaaa):");


        lblHasta.setText("Hasta:");


        btnGenerar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png"))); // NOI18N
        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(this::btnGenerarActionPerformed);

        jScrollPane24.setViewportView(tbIngresos);

        tbIngresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        getContentPane().add(tabs);
        tabs.setBounds(10, 10, 870, 550);
        tabs.addTab("Inventario", new javax.swing.ImageIcon(getClass().getResource("/imagenes/unidad.png")), tabsPanel1); // NOI18N
        tabsPanel1.add(jScrollPane20);
        jScrollPane20.setBounds(10, 10, 840, 430);
        tabsPanel1.add(btnActInventario);
        btnActInventario.setBounds(10, 450, 140, 32);
        tabs.addTab("Productividad", new javax.swing.ImageIcon(getClass().getResource("/imagenes/empleado.png")), tabsPanel2); // NOI18N
        tabsPanel2.add(jScrollPane21);
        jScrollPane21.setBounds(10, 10, 840, 170);
        tabsPanel2.add(jScrollPane22);
        jScrollPane22.setBounds(10, 190, 840, 250);
        tabsPanel2.add(btnActProductividad);
        btnActProductividad.setBounds(10, 450, 140, 32);
        tabs.addTab("Cartera morosa", new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png")), tabsPanel3); // NOI18N
        tabsPanel3.add(jScrollPane23);
        jScrollPane23.setBounds(10, 10, 840, 430);
        tabsPanel3.add(btnActMorosa);
        btnActMorosa.setBounds(10, 450, 140, 32);
        tabs.addTab("Ingresos", new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png")), tabsPanel4); // NOI18N
        tabsPanel4.add(lblDesde);
        lblDesde.setBounds(10, 17, 140, 22);
        tabsPanel4.add(txtDesde);
        txtDesde.setBounds(155, 14, 100, 26);
        tabsPanel4.add(lblHasta);
        lblHasta.setBounds(275, 17, 45, 22);
        tabsPanel4.add(txtHasta);
        txtHasta.setBounds(325, 14, 100, 26);
        tabsPanel4.add(btnGenerar);
        btnGenerar.setBounds(445, 12, 120, 30);
        tabsPanel4.add(jScrollPane24);
        jScrollPane24.setBounds(10, 55, 840, 385);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnActInventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActInventarioActionPerformed
        generarTodo();
    }//GEN-LAST:event_btnActInventarioActionPerformed

    private void btnActProductividadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActProductividadActionPerformed
        generarTodo();
    }//GEN-LAST:event_btnActProductividadActionPerformed

    private void btnActMorosaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActMorosaActionPerformed
        generarTodo();
    }//GEN-LAST:event_btnActMorosaActionPerformed

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        reporteIngresos();
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void generarTodo() {
        reporteInventario();
        reporteProductividad();
        reporteMorosa();
        reporteIngresos();
    }

    private void reporteInventario() {
        DefaultTableModel m = Ui.modelo(tbInventario);
        m.setRowCount(0);
        int[] tot = new int[5];
        for (Proyecto p : sis.proyectos.obtenerProyectos()) {
            for (int t = 1; t <= p.getTorres(); t++) {
                String torre = Proyecto.nombreTorre(t);
                int[] c = new int[5];
                for (Unidad u : sis.unidades.porTorre(p.getCodigo(), torre)) {
                    c[0]++;
                    if (u.getEstado().equals(Unidad.DISPONIBLE)) c[1]++;
                    else if (u.getEstado().equals(Unidad.SEPARADA)) c[2]++;
                    else if (u.getEstado().equals(Unidad.VENDIDA)) c[3]++;
                    else c[4]++;
                }
                for (int i = 0; i < 5; i++) tot[i] += c[i];
                m.addRow(new Object[]{p.getCodigo(), torre, c[0], c[1], c[2], c[3], c[4], pct(c[3] + c[4], c[0])});
            }
        }
        m.addRow(new Object[]{"TOTAL", "", tot[0], tot[1], tot[2], tot[3], tot[4], pct(tot[3] + tot[4], tot[0])});
    }

    private String pct(int parte, int total) {
        return total == 0 ? "0.0%" : String.format("%.1f%%", 100.0 * parte / total);
    }

    private void reporteProductividad() {
        DefaultTableModel ma = Ui.modelo(tbAsesores);
        ma.setRowCount(0);
        int totVentas = 0;
        double totMonto = 0;
        for (Empleado e : sis.empleados.obtenerEmpleados()) {
            if (!e.getRol().equals(Usuario.ASESOR)) continue;
            int n = 0;
            double monto = 0;
            for (Venta v : sis.ventas.obtenerVentas()) {
                boolean cerrada = v.getEstado().equals(Venta.FIRMADA) || v.getEstado().equals(Venta.MOROSIDAD) || v.getEstado().equals(Venta.ENTREGADA);
                if (cerrada && v.getAsesor().equals(e.getUsuario())) { n++; monto += v.getPrecioTotal(); }
            }
            totVentas += n;
            totMonto += monto;
            ma.addRow(new Object[]{e.getNombreCompleto() + " (" + e.getUsuario() + ")", n, String.format("%,.2f", monto)});
        }
        ma.addRow(new Object[]{"TOTAL", totVentas, String.format("%,.2f", totMonto)});

        DefaultTableModel mi = Ui.modelo(tbIngenieros);
        mi.setRowCount(0);
        RegistroAvance[] regs = sis.avances.obtenerRegistros();
        for (Empleado e : sis.empleados.obtenerEmpleados()) {
            if (!e.getRol().equals(Usuario.INGENIERO)) continue;
            for (Proyecto p : sis.proyectos.obtenerProyectos()) {
                int n = 0;
                for (RegistroAvance r : regs) if (r.getIngeniero().equals(e.getUsuario()) && r.getCodProyecto().equals(p.getCodigo())) n++;
                if (n == 0 && !p.getCodigo().equals(e.getCodProyecto())) continue;
                double suma = 0;
                for (int t = 1; t <= p.getTorres(); t++) suma += sis.avances.ponderadoTorre(p.getCodigo(), Proyecto.nombreTorre(t));
                mi.addRow(new Object[]{e.getNombreCompleto() + " (" + e.getUsuario() + ")", p.getCodigo() + " - " + p.getNombre(), n,
                    String.format("%.1f", suma / p.getTorres())});
            }
        }
    }

    private void reporteMorosa() {
        DefaultTableModel m = Ui.modelo(tbMorosa);
        m.setRowCount(0);
        double totDeuda = 0, totMora = 0;
        int totCuotas = 0;
        for (Venta v : sis.ventas.obtenerVentas()) {
            if (v.estaCerrada()) continue;
            int vencidas = 0;
            for (Cuota c : v.getCronograma()) if (c.estaVencida(sis.getHoy())) vencidas++;
            if (vencidas == 0) continue;
            Cliente c = sis.clientes.buscar(v.getDniCliente());
            double deuda = sis.ventas.montoVencido(v), mora = sis.ventas.moraVigente(v);
            totDeuda += deuda;
            totMora += mora;
            totCuotas += vencidas;
            m.addRow(new Object[]{v.getNroContrato(), c == null ? "" : c.getNombreCompleto(), v.getDniCliente(), vencidas,
                String.format("%,.2f", deuda), String.format("%,.2f", mora), sis.ventas.maxDiasAtraso(v), v.getEstado()});
        }
        m.addRow(new Object[]{"TOTAL", "", "", totCuotas, String.format("%,.2f", totDeuda), String.format("%,.2f", totMora), "", ""});
    }

    private void reporteIngresos() {
        DefaultTableModel m = Ui.modelo(tbIngresos);
        m.setRowCount(0);
        LocalDate d, h;
        try {
            d = Fechas.parsear(txtDesde.getText(), "Desde");
            h = Fechas.parsear(txtHasta.getText(), "Hasta");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
            return;
        }
        if (d.isAfter(h)) { Ui.error(this, "La fecha inicial no puede ser posterior a la fecha final."); return; }
        double[] tot = new double[6];
        for (Proyecto p : sis.proyectos.obtenerProyectos()) {
            double[] s = new double[6];
            for (Comprobante c : sis.comprobantes.obtenerComprobantes()) {
                if (!c.getCodProyecto().equals(p.getCodigo()) || c.getFecha().isBefore(d) || c.getFecha().isAfter(h)) continue;
                s[0] += c.getMontoUnidad();
                s[1] += c.getMontoAdicionales();
                s[2] += c.getMontoPaquete();
                s[3] += c.getMora();
                s[4] += c.getIgv();
                s[5] += c.getTotal();
            }
            for (int i = 0; i < 6; i++) tot[i] += s[i];
            m.addRow(new Object[]{p.getCodigo() + " - " + p.getNombre(), f(s[0]), f(s[1]), f(s[2]), f(s[3]), f(s[4]), f(s[5])});
        }
        m.addRow(new Object[]{"TOTAL", f(tot[0]), f(tot[1]), f(tot[2]), f(tot[3]), f(tot[4]), f(tot[5])});
    }

    private String f(double v) { return String.format("%,.2f", v); }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActInventario;
    private javax.swing.JButton btnActMorosa;
    private javax.swing.JButton btnActProductividad;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JScrollPane jScrollPane21;
    private javax.swing.JScrollPane jScrollPane22;
    private javax.swing.JScrollPane jScrollPane23;
    private javax.swing.JScrollPane jScrollPane24;
    private javax.swing.JLabel lblDesde;
    private javax.swing.JLabel lblHasta;
    private javax.swing.JTabbedPane tabs;
    private javax.swing.JPanel tabsPanel1;
    private javax.swing.JPanel tabsPanel2;
    private javax.swing.JPanel tabsPanel3;
    private javax.swing.JPanel tabsPanel4;
    private javax.swing.JTable tbAsesores;
    private javax.swing.JTable tbIngenieros;
    private javax.swing.JTable tbIngresos;
    private javax.swing.JTable tbInventario;
    private javax.swing.JTable tbMorosa;
    private javax.swing.JTextField txtDesde;
    private javax.swing.JTextField txtHasta;
    // End of variables declaration//GEN-END:variables
}
