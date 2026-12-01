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

public class frmAdicionales extends javax.swing.JFrame {

    private final Sistema sis;

    public frmAdicionales(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cambiarProyecto();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        cboProyecto.setModel(new DefaultComboBoxModel<>(sis.proyectos.obtenerProyectos()));
        Ui.configurarTabla(tbAdicional, "Código", "Nombre", "Precio (S/)", "Disponible");
        Ui.configurarTabla(tbPaquete, "Código", "Nombre", "Composición", "Suma individual (S/)", "Precio promocional (S/)");
        // la composición del paquete permite editar la cantidad incluida (columna 3)
        DefaultTableModel mc = new DefaultTableModel(new String[]{"Código", "Adicional", "Precio (S/)", "Cantidad incluida"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 3; }
        };
        tbComposicion.setModel(mc);
        tbComposicion.setRowHeight(22);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        tabs = new javax.swing.JTabbedPane();
        tabsPanel1 = new javax.swing.JPanel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        btnAdRegistrar = new javax.swing.JButton();
        btnAdActualizar = new javax.swing.JButton();
        btnAdEliminar = new javax.swing.JButton();
        btnAdLimpiar = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        tbAdicional = new javax.swing.JTable();
        tabsPanel2 = new javax.swing.JPanel();
        lblPqCodigo = new javax.swing.JLabel();
        txtPqCodigo = new javax.swing.JTextField();
        lblPqNombre = new javax.swing.JLabel();
        txtPqNombre = new javax.swing.JTextField();
        lblPqPrecio = new javax.swing.JLabel();
        txtPqPrecio = new javax.swing.JTextField();
        lblSuma = new javax.swing.JLabel();
        lblIncluir = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tbComposicion = new javax.swing.JTable();
        btnPqRegistrar = new javax.swing.JButton();
        btnPqActualizar = new javax.swing.JButton();
        btnPqEliminar = new javax.swing.JButton();
        btnPqLimpiar = new javax.swing.JButton();
        jScrollPane7 = new javax.swing.JScrollPane();
        tbPaquete = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Mantenimiento de Adicionales y Paquetes :.");
        setPreferredSize(new java.awt.Dimension(800, 620));
        getContentPane().setLayout(null);

        lblProyecto.setText("Proyecto:");

        cboProyecto.addActionListener(this::cboProyectoActionPerformed);


        tabsPanel1.setLayout(null);

        lblCodigo.setText("Código");


        lblNombre.setText("Nombre");


        lblPrecio.setText("Precio (S/)");


        lblCantidad.setText("Cantidad disponible");


        btnAdRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnAdRegistrar.setText("Registrar");
        btnAdRegistrar.addActionListener(this::btnAdRegistrarActionPerformed);

        btnAdActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnAdActualizar.setText("Actualizar");
        btnAdActualizar.addActionListener(this::btnAdActualizarActionPerformed);

        btnAdEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btnAdEliminar.setText("Eliminar");
        btnAdEliminar.addActionListener(this::btnAdEliminarActionPerformed);

        btnAdLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar.png"))); // NOI18N
        btnAdLimpiar.setText("Limpiar");
        btnAdLimpiar.addActionListener(this::btnAdLimpiarActionPerformed);

        jScrollPane5.setViewportView(tbAdicional);

        tbAdicional.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbAdicional.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbAdicionalMouseClicked(evt);
            }
        });
        tbAdicional.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbAdicionalKeyReleased(evt);
            }
        });

        tabsPanel2.setLayout(null);

        lblPqCodigo.setText("Código");


        lblPqNombre.setText("Nombre");


        lblPqPrecio.setText("Precio promocional (S/)");


        lblSuma.setText(" ");

        lblIncluir.setText("Indique la cantidad de cada adicional incluida en el paquete:");

        jScrollPane6.setViewportView(tbComposicion);

        tbComposicion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));

        btnPqRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnPqRegistrar.setText("Registrar");
        btnPqRegistrar.addActionListener(this::btnPqRegistrarActionPerformed);

        btnPqActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/update_rotation.png"))); // NOI18N
        btnPqActualizar.setText("Actualizar");
        btnPqActualizar.addActionListener(this::btnPqActualizarActionPerformed);

        btnPqEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/delete_remove.png"))); // NOI18N
        btnPqEliminar.setText("Eliminar");
        btnPqEliminar.addActionListener(this::btnPqEliminarActionPerformed);

        btnPqLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/limpiar.png"))); // NOI18N
        btnPqLimpiar.setText("Limpiar");
        btnPqLimpiar.addActionListener(this::btnPqLimpiarActionPerformed);

        jScrollPane7.setViewportView(tbPaquete);

        tbPaquete.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tbPaquete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbPaqueteMouseClicked(evt);
            }
        });
        tbPaquete.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbPaqueteKeyReleased(evt);
            }
        });

        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(20, 15, 70, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(95, 13, 360, 26);
        getContentPane().add(tabs);
        tabs.setBounds(10, 50, 770, 520);
        tabs.addTab("Adicionales", new javax.swing.ImageIcon(getClass().getResource("/imagenes/adicional.png")), tabsPanel1); // NOI18N
        tabsPanel1.add(lblCodigo);
        lblCodigo.setBounds(20, 20, 80, 22);
        tabsPanel1.add(txtCodigo);
        txtCodigo.setBounds(105, 18, 100, 26);
        tabsPanel1.add(lblNombre);
        lblNombre.setBounds(230, 20, 60, 22);
        tabsPanel1.add(txtNombre);
        txtNombre.setBounds(295, 18, 250, 26);
        tabsPanel1.add(lblPrecio);
        lblPrecio.setBounds(20, 54, 80, 22);
        tabsPanel1.add(txtPrecio);
        txtPrecio.setBounds(105, 52, 100, 26);
        tabsPanel1.add(lblCantidad);
        lblCantidad.setBounds(230, 54, 130, 22);
        tabsPanel1.add(txtCantidad);
        txtCantidad.setBounds(365, 52, 80, 26);
        tabsPanel1.add(btnAdRegistrar);
        btnAdRegistrar.setBounds(20, 95, 125, 32);
        tabsPanel1.add(btnAdActualizar);
        btnAdActualizar.setBounds(155, 95, 130, 32);
        tabsPanel1.add(btnAdEliminar);
        btnAdEliminar.setBounds(295, 95, 120, 32);
        tabsPanel1.add(btnAdLimpiar);
        btnAdLimpiar.setBounds(425, 95, 110, 32);
        tabsPanel1.add(jScrollPane5);
        jScrollPane5.setBounds(20, 140, 720, 330);
        tabs.addTab("Paquetes promocionales", new javax.swing.ImageIcon(getClass().getResource("/imagenes/venta.png")), tabsPanel2); // NOI18N
        tabsPanel2.add(lblPqCodigo);
        lblPqCodigo.setBounds(20, 15, 80, 22);
        tabsPanel2.add(txtPqCodigo);
        txtPqCodigo.setBounds(105, 13, 100, 26);
        tabsPanel2.add(lblPqNombre);
        lblPqNombre.setBounds(230, 15, 60, 22);
        tabsPanel2.add(txtPqNombre);
        txtPqNombre.setBounds(295, 13, 250, 26);
        tabsPanel2.add(lblPqPrecio);
        lblPqPrecio.setBounds(20, 49, 150, 22);
        tabsPanel2.add(txtPqPrecio);
        txtPqPrecio.setBounds(175, 47, 100, 26);
        tabsPanel2.add(lblSuma);
        lblSuma.setBounds(300, 49, 440, 22);
        tabsPanel2.add(lblIncluir);
        lblIncluir.setBounds(20, 80, 500, 22);
        tabsPanel2.add(jScrollPane6);
        jScrollPane6.setBounds(20, 103, 720, 120);
        tabsPanel2.add(btnPqRegistrar);
        btnPqRegistrar.setBounds(20, 230, 125, 32);
        tabsPanel2.add(btnPqActualizar);
        btnPqActualizar.setBounds(155, 230, 130, 32);
        tabsPanel2.add(btnPqEliminar);
        btnPqEliminar.setBounds(295, 230, 120, 32);
        tabsPanel2.add(btnPqLimpiar);
        btnPqLimpiar.setBounds(425, 230, 110, 32);
        tabsPanel2.add(jScrollPane7);
        jScrollPane7.setBounds(20, 272, 720, 205);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void btnAdRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdRegistrarActionPerformed
        regAd();
    }//GEN-LAST:event_btnAdRegistrarActionPerformed

    private void btnAdActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdActualizarActionPerformed
        actAd();
    }//GEN-LAST:event_btnAdActualizarActionPerformed

    private void btnAdEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdEliminarActionPerformed
        elimAd();
    }//GEN-LAST:event_btnAdEliminarActionPerformed

    private void btnAdLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdLimpiarActionPerformed
        limpiarAd();
    }//GEN-LAST:event_btnAdLimpiarActionPerformed

    private void tbAdicionalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbAdicionalMouseClicked
        selAd();
    }//GEN-LAST:event_tbAdicionalMouseClicked

    private void tbAdicionalKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbAdicionalKeyReleased
        selAd();
    }//GEN-LAST:event_tbAdicionalKeyReleased

    private void btnPqRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPqRegistrarActionPerformed
        regPq();
    }//GEN-LAST:event_btnPqRegistrarActionPerformed

    private void btnPqActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPqActualizarActionPerformed
        actPq();
    }//GEN-LAST:event_btnPqActualizarActionPerformed

    private void btnPqEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPqEliminarActionPerformed
        elimPq();
    }//GEN-LAST:event_btnPqEliminarActionPerformed

    private void btnPqLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPqLimpiarActionPerformed
        limpiarPq();
    }//GEN-LAST:event_btnPqLimpiarActionPerformed

    private void tbPaqueteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbPaqueteMouseClicked
        selPq();
    }//GEN-LAST:event_tbPaqueteMouseClicked

    private void tbPaqueteKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbPaqueteKeyReleased
        selPq();
    }//GEN-LAST:event_tbPaqueteKeyReleased

    private Proyecto proyecto() { return (Proyecto) cboProyecto.getSelectedItem(); }

    // ------------------------------------------------------------ adicionales
    private Adicional leerAd() {
        Proyecto p = proyecto();
        if (p == null) throw new IllegalArgumentException("Seleccione un proyecto.");
        String cod = Ui.texto(txtCodigo, "Código").toUpperCase();
        String nom = Ui.texto(txtNombre, "Nombre");
        double precio = Ui.decimal(txtPrecio, "Precio");
        if (precio <= 0) throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        int cant = Ui.entero(txtCantidad, "Cantidad disponible");
        return new Adicional(cod, p.getCodigo(), nom, precio, cant);
    }

    private void regAd() {
        try {
            String err = sis.adicionales.registrar(leerAd());
            if (err != null) { Ui.error(this, err); return; }
            cargarAdicionales();
            limpiarAd();
            Ui.info(this, "Adicional registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actAd() {
        try {
            String err = sis.adicionales.actualizar(leerAd());
            if (err != null) { Ui.error(this, err); return; }
            cargarAdicionales();
            Ui.info(this, "Adicional actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void elimAd() {
        int f = tbAdicional.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione un adicional de la tabla."); return; }
        String cod = (String) tbAdicional.getValueAt(f, 0);
        String proy = proyecto().getCodigo();
        if (sis.paquetes.usaAdicional(proy, cod)) { Ui.error(this, "El adicional forma parte de un paquete promocional."); return; }
        if (sis.ventas.tieneVentasAdicional(proy, cod)) { Ui.error(this, "El adicional ya fue vendido y no puede eliminarse."); return; }
        if (!Ui.confirmar(this, "¿Eliminar el adicional " + cod + "?")) return;
        sis.adicionales.eliminar(proy, cod);
        cargarAdicionales();
        cargarComposicion(null);
        limpiarAd();
    }

    private void selAd() {
        int f = tbAdicional.getSelectedRow();
        if (f < 0) return;
        Adicional a = sis.adicionales.buscar(proyecto().getCodigo(), (String) tbAdicional.getValueAt(f, 0));
        if (a == null) return;
        txtCodigo.setText(a.getCodigo());
        txtCodigo.setEnabled(false);
        txtNombre.setText(a.getNombre());
        txtPrecio.setText(String.valueOf(a.getPrecio()));
        txtCantidad.setText(String.valueOf(a.getCantidad()));
    }

    private void limpiarAd() {
        tbAdicional.clearSelection();
        txtCodigo.setEnabled(true);
        txtCodigo.setText(""); txtNombre.setText(""); txtPrecio.setText(""); txtCantidad.setText("");
    }

    private void cargarAdicionales() {
        DefaultTableModel m = Ui.modelo(tbAdicional);
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (Adicional a : sis.adicionales.porProyecto(p.getCodigo()))
            m.addRow(new Object[]{a.getCodigo(), a.getNombre(), String.format("%,.2f", a.getPrecio()), a.getCantidad()});
    }

    // ------------------------------------------------------------ paquetes
    /** Llena la tabla editable de composicion con los adicionales del proyecto; marca los del paquete dado. */
    private void cargarComposicion(Paquete pq) {
        DefaultTableModel m = Ui.modelo(tbComposicion);
        if (tbComposicion.isEditing()) tbComposicion.getCellEditor().stopCellEditing();
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (Adicional a : sis.adicionales.porProyecto(p.getCodigo()))
            m.addRow(new Object[]{a.getCodigo(), a.getNombre(), String.format("%,.2f", a.getPrecio()), pq == null ? "0" : String.valueOf(pq.cantidadDe(a.getCodigo()))});
    }

    private Paquete leerPq() {
        Proyecto p = proyecto();
        if (p == null) throw new IllegalArgumentException("Seleccione un proyecto.");
        if (tbComposicion.isEditing()) tbComposicion.getCellEditor().stopCellEditing();
        String cod = Ui.texto(txtPqCodigo, "Código").toUpperCase();
        String nom = Ui.texto(txtPqNombre, "Nombre");
        double precio = Ui.decimal(txtPqPrecio, "Precio promocional");
        if (precio <= 0) throw new IllegalArgumentException("El precio promocional debe ser mayor a 0.");
        ArrayList<String> lista = new ArrayList<>();
        DefaultTableModel m = Ui.modelo(tbComposicion);
        for (int i = 0; i < m.getRowCount(); i++) {
            int n;
            try {
                n = Integer.parseInt(String.valueOf(m.getValueAt(i, 3)).trim());
            } catch (NumberFormatException ex) {
                throw new IllegalArgumentException("La cantidad incluida de \"" + m.getValueAt(i, 1) + "\" no es válida.");
            }
            if (n < 0) throw new IllegalArgumentException("La cantidad incluida no puede ser negativa.");
            for (int k = 0; k < n; k++) lista.add((String) m.getValueAt(i, 0));
        }
        if (lista.isEmpty()) throw new IllegalArgumentException("El paquete debe incluir al menos un adicional.");
        return new Paquete(cod, p.getCodigo(), nom, lista.toArray(new String[0]), precio);
    }

    private void regPq() {
        try {
            String err = sis.paquetes.registrar(leerPq());
            if (err != null) { Ui.error(this, err); return; }
            cargarPaquetes();
            limpiarPq();
            Ui.info(this, "Paquete registrado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void actPq() {
        try {
            String err = sis.paquetes.actualizar(leerPq());
            if (err != null) { Ui.error(this, err); return; }
            cargarPaquetes();
            Ui.info(this, "Paquete actualizado correctamente.");
        } catch (IllegalArgumentException ex) {
            Ui.error(this, ex.getMessage());
        }
    }

    private void elimPq() {
        int f = tbPaquete.getSelectedRow();
        if (f < 0) { Ui.error(this, "Seleccione un paquete de la tabla."); return; }
        String cod = (String) tbPaquete.getValueAt(f, 0);
        String proy = proyecto().getCodigo();
        if (sis.ventas.tieneVentasPaquete(proy, cod)) { Ui.error(this, "El paquete ya fue vendido y no puede eliminarse."); return; }
        if (!Ui.confirmar(this, "¿Eliminar el paquete " + cod + "?")) return;
        sis.paquetes.eliminar(proy, cod);
        cargarPaquetes();
        limpiarPq();
    }

    private void selPq() {
        int f = tbPaquete.getSelectedRow();
        if (f < 0) return;
        Paquete pq = sis.paquetes.buscar(proyecto().getCodigo(), (String) tbPaquete.getValueAt(f, 0));
        if (pq == null) return;
        txtPqCodigo.setText(pq.getCodigo());
        txtPqCodigo.setEnabled(false);
        txtPqNombre.setText(pq.getNombre());
        txtPqPrecio.setText(String.valueOf(pq.getPrecioPromo()));
        cargarComposicion(pq);
        lblSuma.setText("Suma individual: " + Ui.money(sumaIndividual(pq)) + " (el precio promocional no se recalcula)");
    }

    private double sumaIndividual(Paquete pq) {
        double t = 0;
        for (String c : pq.getCodAdicionales()) {
            Adicional a = sis.adicionales.buscar(pq.getCodProyecto(), c);
            if (a != null) t += a.getPrecio();
        }
        return t;
    }

    private String composicion(Paquete pq) {
        StringBuilder sb = new StringBuilder();
        for (Adicional a : sis.adicionales.porProyecto(pq.getCodProyecto())) {
            int n = pq.cantidadDe(a.getCodigo());
            if (n > 0) sb.append(sb.length() > 0 ? ", " : "").append(a.getNombre()).append(" x").append(n);
        }
        return sb.toString();
    }

    private void limpiarPq() {
        tbPaquete.clearSelection();
        txtPqCodigo.setEnabled(true);
        txtPqCodigo.setText(""); txtPqNombre.setText(""); txtPqPrecio.setText(""); lblSuma.setText(" ");
        cargarComposicion(null);
    }

    private void cargarPaquetes() {
        DefaultTableModel m = Ui.modelo(tbPaquete);
        m.setRowCount(0);
        Proyecto p = proyecto();
        if (p == null) return;
        for (Paquete pq : sis.paquetes.porProyecto(p.getCodigo()))
            m.addRow(new Object[]{pq.getCodigo(), pq.getNombre(), composicion(pq), String.format("%,.2f", sumaIndividual(pq)),
                String.format("%,.2f", pq.getPrecioPromo())});
    }

    private void cambiarProyecto() {
        cargarAdicionales();
        cargarPaquetes();
        limpiarAd();
        limpiarPq();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdActualizar;
    private javax.swing.JButton btnAdEliminar;
    private javax.swing.JButton btnAdLimpiar;
    private javax.swing.JButton btnAdRegistrar;
    private javax.swing.JButton btnPqActualizar;
    private javax.swing.JButton btnPqEliminar;
    private javax.swing.JButton btnPqLimpiar;
    private javax.swing.JButton btnPqRegistrar;
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblIncluir;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPqCodigo;
    private javax.swing.JLabel lblPqNombre;
    private javax.swing.JLabel lblPqPrecio;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblSuma;
    private javax.swing.JTabbedPane tabs;
    private javax.swing.JPanel tabsPanel1;
    private javax.swing.JPanel tabsPanel2;
    private javax.swing.JTable tbAdicional;
    private javax.swing.JTable tbComposicion;
    private javax.swing.JTable tbPaquete;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPqCodigo;
    private javax.swing.JTextField txtPqNombre;
    private javax.swing.JTextField txtPqPrecio;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
