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

public class frmVistaTorres extends javax.swing.JFrame {

    private final Sistema sis;
    private static final Color C_DISPONIBLE = new Color(46, 160, 90);
    private static final Color C_SEPARADA = new Color(235, 165, 35);
    private static final Color C_VENDIDA = new Color(200, 60, 60);
    private static final Color C_ENTREGADA = new Color(50, 110, 200);

    public frmVistaTorres(Sistema sis) {
        this.sis = sis;
        initComponents();
        configurar();
        cambiarProyecto();
    }

    /** Ajustes posteriores al diseño visual (modelos de tablas, combos, etc.). */
    private void configurar() {
        cboProyecto.setModel(new DefaultComboBoxModel<>(sis.proyectos.obtenerProyectos()));
        grilla.setLayout(new GridBagLayout());
        lblResumen.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProyecto = new javax.swing.JLabel();
        cboProyecto = new javax.swing.JComboBox<>();
        lblTorre = new javax.swing.JLabel();
        cboTorre = new javax.swing.JComboBox<>();
        lblLeyDisponible = new javax.swing.JLabel();
        lblLeySeparada = new javax.swing.JLabel();
        lblLeyVendida = new javax.swing.JLabel();
        lblLeyEntregada = new javax.swing.JLabel();
        jScrollPane19 = new javax.swing.JScrollPane();
        grilla = new javax.swing.JPanel();
        lblResumen = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(".: Vista por Torre y Piso :.");
        setPreferredSize(new java.awt.Dimension(840, 620));
        getContentPane().setLayout(null);

        lblProyecto.setText("Proyecto:");

        cboProyecto.addActionListener(this::cboProyectoActionPerformed);

        lblTorre.setText("Torre:");

        cboTorre.addActionListener(this::cboTorreActionPerformed);

        lblLeyDisponible.setText("Disponible");
        lblLeyDisponible.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeyDisponible.setForeground(new java.awt.Color(255, 255, 255));
        lblLeyDisponible.setBackground(new java.awt.Color(46, 160, 90));
        lblLeyDisponible.setOpaque(true);

        lblLeySeparada.setText("Separada");
        lblLeySeparada.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeySeparada.setForeground(new java.awt.Color(255, 255, 255));
        lblLeySeparada.setBackground(new java.awt.Color(235, 165, 35));
        lblLeySeparada.setOpaque(true);

        lblLeyVendida.setText("Vendida");
        lblLeyVendida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeyVendida.setForeground(new java.awt.Color(255, 255, 255));
        lblLeyVendida.setBackground(new java.awt.Color(200, 60, 60));
        lblLeyVendida.setOpaque(true);

        lblLeyEntregada.setText("Entregada");
        lblLeyEntregada.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeyEntregada.setForeground(new java.awt.Color(255, 255, 255));
        lblLeyEntregada.setBackground(new java.awt.Color(50, 110, 200));
        lblLeyEntregada.setOpaque(true);

        jScrollPane19.setViewportView(grilla);

        grilla.setLayout(null);

        lblResumen.setText(" ");

        getContentPane().add(lblProyecto);
        lblProyecto.setBounds(15, 15, 60, 22);
        getContentPane().add(cboProyecto);
        cboProyecto.setBounds(80, 13, 300, 26);
        getContentPane().add(lblTorre);
        lblTorre.setBounds(395, 15, 45, 22);
        getContentPane().add(cboTorre);
        cboTorre.setBounds(445, 13, 80, 26);
        getContentPane().add(lblLeyDisponible);
        lblLeyDisponible.setBounds(15, 48, 85, 24);
        getContentPane().add(lblLeySeparada);
        lblLeySeparada.setBounds(105, 48, 85, 24);
        getContentPane().add(lblLeyVendida);
        lblLeyVendida.setBounds(195, 48, 85, 24);
        getContentPane().add(lblLeyEntregada);
        lblLeyEntregada.setBounds(285, 48, 85, 24);
        getContentPane().add(jScrollPane19);
        jScrollPane19.setBounds(15, 85, 800, 440);
        getContentPane().add(lblResumen);
        lblResumen.setBounds(15, 535, 800, 22);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cboProyectoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboProyectoActionPerformed
        cambiarProyecto();
    }//GEN-LAST:event_cboProyectoActionPerformed

    private void cboTorreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTorreActionPerformed
        dibujar();
    }//GEN-LAST:event_cboTorreActionPerformed

    private Color color(String estado) {
        if (estado.equals(Unidad.DISPONIBLE)) return C_DISPONIBLE;
        if (estado.equals(Unidad.SEPARADA)) return C_SEPARADA;
        if (estado.equals(Unidad.VENDIDA)) return C_VENDIDA;
        return C_ENTREGADA;
    }

    private void cambiarProyecto() {
        cboTorre.removeAllItems();
        Proyecto p = (Proyecto) cboProyecto.getSelectedItem();
        if (p != null) for (int t = 1; t <= p.getTorres(); t++) cboTorre.addItem(Proyecto.nombreTorre(t));
        dibujar();
    }

    private void dibujar() {
        grilla.removeAll();
        Proyecto p = (Proyecto) cboProyecto.getSelectedItem();
        String torre = (String) cboTorre.getSelectedItem();
        if (p == null || torre == null) { grilla.revalidate(); grilla.repaint(); return; }
        Unidad[] unidades = sis.unidades.porTorre(p.getCodigo(), torre);
        int[] cont = new int[4];
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 3, 3, 3);
        g.fill = GridBagConstraints.BOTH;
        for (int piso = p.getPisos(); piso >= 1; piso--) {
            int fila = p.getPisos() - piso;
            g.gridy = fila;
            g.gridx = 0;
            JLabel lp = new JLabel("Piso " + piso, SwingConstants.RIGHT);
            lp.setPreferredSize(new Dimension(60, 44));
            grilla.add(lp, g);
            int col = 1;
            for (Unidad u : unidades) {
                if (u.getPiso() != piso) continue;
                g.gridx = col++;
                grilla.add(celda(u), g);
                cont[estadoIndex(u.getEstado())]++;
            }
        }
        lblResumen.setText("Torre " + torre + ":  Disponibles " + cont[0] + "   |   Separadas " + cont[1] + "   |   Vendidas " + cont[2]
                + "   |   Entregadas " + cont[3] + "   |   Total " + unidades.length);
        grilla.revalidate();
        grilla.repaint();
    }

    private int estadoIndex(String e) {
        for (int i = 0; i < Unidad.ESTADOS.length; i++) if (Unidad.ESTADOS[i].equals(e)) return i;
        return 0;
    }

    private JLabel celda(Unidad u) {
        JLabel l = new JLabel(u.getCodigo(), SwingConstants.CENTER);
        l.setOpaque(true);
        l.setBackground(color(u.getEstado()));
        l.setForeground(Color.WHITE);
        l.setPreferredSize(new Dimension(86, 44));
        l.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        l.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        l.setToolTipText(u.getTipo() + " - " + u.getAreaTechada() + " m² - " + u.getEstado());
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                Ui.info(frmVistaTorres.this, "Unidad " + u.getCodigo() + " (Torre " + u.getTorre() + ", piso " + u.getPiso() + ")\n"
                        + "Tipo: " + u.getTipo() + "\nÁrea techada: " + u.getAreaTechada() + " m²   Área libre: " + u.getAreaLibre() + " m²\n"
                        + "Dormitorios: " + u.getDormitorios() + "   Vista: " + u.getVista() + "\n"
                        + "Precio: " + Ui.money(u.calcularPrecio()) + "\nEstado: " + u.getEstado());
            }
        });
        return l;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<clases.Proyecto> cboProyecto;
    private javax.swing.JComboBox<String> cboTorre;
    private javax.swing.JPanel grilla;
    private javax.swing.JScrollPane jScrollPane19;
    private javax.swing.JLabel lblLeyDisponible;
    private javax.swing.JLabel lblLeyEntregada;
    private javax.swing.JLabel lblLeySeparada;
    private javax.swing.JLabel lblLeyVendida;
    private javax.swing.JLabel lblProyecto;
    private javax.swing.JLabel lblResumen;
    private javax.swing.JLabel lblTorre;
    // End of variables declaration//GEN-END:variables
}
