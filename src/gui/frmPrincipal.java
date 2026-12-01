package gui;

import clases.Empleado;
import clases.Usuario;
import gestion.Sistema;
import java.awt.Cursor;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import utilitario.EscritorioPersonalizado;
import utilitario.Fechas;
import utilitario.Ui;

public class frmPrincipal extends javax.swing.JFrame {

    private final Sistema sis;
    private final Empleado empleado;
    private final EscritorioPersonalizado escritorio;
    private final Runnable[] acciones = new Runnable[3];

    public frmPrincipal(Sistema sis) {
        this.sis = sis;
        this.empleado = sis.sesion;
        escritorio = new EscritorioPersonalizado("/imagenes/fondo.jpg");
        setContentPane(escritorio);
        initComponents();
        setIconImage(Ui.icono("logo.png").getImage());
        cargarPermisos();
        addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) { acomodar(); }
        });
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    /** Ajusta la cabecera y centra las tarjetas al cambiar el tamaño de la ventana. */
    private void acomodar() {
        int w = getContentPane().getWidth();
        int h = getContentPane().getHeight();
        pnlCabecera.setSize(w, 80);
        pnlTarjetas.setLocation(Math.max(0, (w - pnlTarjetas.getWidth()) / 2), Math.max(90, (h - pnlTarjetas.getHeight()) / 2 + 40));
    }

    private void abrir(JFrame f) {
        f.setLocationRelativeTo(this);
        f.setVisible(true);
    }

    private void abrirTarjeta(int n) { acciones[n - 1].run(); }

    private void configurarTarjeta(int n, JLabel lbl, String titulo, String imagen, Runnable accion) {
        lbl.setText(titulo);
        lbl.setIcon(Ui.icono(imagen));
        lbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        acciones[n - 1] = accion;
    }

    /** Muestra solo los menús y tarjetas habilitados para el rol (RF09). */
    private void cargarPermisos() {
        String rol = empleado.getRol();
        boolean admin = rol.equals(Usuario.ADMIN);
        boolean asesor = rol.equals(Usuario.ASESOR);
        boolean ing = rol.equals(Usuario.INGENIERO);
        mnMantenimiento.setVisible(admin);
        mnVentas.setVisible(asesor);
        mnObra.setVisible(ing);
        mnReportes.setVisible(admin);
        mnitmFecha.setVisible(admin);
        lblBienvenida.setText("Bienvenido(a), " + empleado.getNombreCompleto() + "  |  Rol: " + rol);
        actualizarFecha();
        if (admin) {
            configurarTarjeta(1, lblTarjeta1, "Proyectos", "ref_proyectos.png", () -> abrir(new frmProyectos(sis)));
            configurarTarjeta(2, lblTarjeta2, "Unidades", "ref_ventas.png", () -> abrir(new frmUnidades(sis)));
            configurarTarjeta(3, lblTarjeta3, "Reportes", "ref_obra.png", () -> abrir(new frmReportes(sis)));
        } else if (asesor) {
            configurarTarjeta(1, lblTarjeta1, "Clientes", "ref_proyectos.png", () -> abrir(new frmClientes(sis)));
            configurarTarjeta(2, lblTarjeta2, "Ventas", "ref_ventas.png", () -> abrir(new frmVentas(sis)));
            configurarTarjeta(3, lblTarjeta3, "Pagos", "ref_obra.png", () -> abrir(new frmPagos(sis)));
        } else {
            configurarTarjeta(1, lblTarjeta1, "Avance de obra", "ref_proyectos.png", () -> abrir(new frmAvanceObra(sis)));
            configurarTarjeta(2, lblTarjeta2, "Entrega y postventa", "ref_ventas.png", () -> abrir(new frmEntrega(sis)));
            configurarTarjeta(3, lblTarjeta3, "Vista por torre", "ref_obra.png", () -> abrir(new frmVistaTorres(sis)));
        }
    }

    private void actualizarFecha() {
        lblFecha.setText("Fecha del sistema: " + Fechas.formatear(sis.getHoy()));
    }

    private void avanzarFecha() {
        String s = JOptionPane.showInputDialog(this,
                "Fecha actual del sistema: " + Fechas.formatear(sis.getHoy())
                + "\n¿Cuántos días desea avanzar?\n(Sirve para probar separaciones vencidas y morosidad)", "30");
        if (s == null) return;
        try {
            int dias = Integer.parseInt(s.trim());
            if (dias < 1 || dias > 3650) throw new NumberFormatException();
            sis.avanzarDias(dias);
            actualizarFecha();
            Ui.info(this, "Nueva fecha del sistema: " + Fechas.formatear(sis.getHoy())
                    + "\nSe actualizaron los estados de las ventas (separaciones vencidas y morosidad).");
        } catch (NumberFormatException ex) {
            Ui.error(this, "Ingrese un número entero de días entre 1 y 3650.");
        }
    }

    private void cerrarSesion() {
        sis.sesion = null;
        new frmLogin(sis).setVisible(true);
        dispose();
    }

    private void salir() {
        if (Ui.confirmar(this, "¿Desea salir del sistema?")) System.exit(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCabecera = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblBienvenida = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        pnlTarjetas = new javax.swing.JPanel();
        lblTarjeta1 = new javax.swing.JLabel();
        lblTarjeta2 = new javax.swing.JLabel();
        lblTarjeta3 = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        mnMantenimiento = new javax.swing.JMenu();
        mnitmEmpleados = new javax.swing.JMenuItem();
        mnitmProyectos = new javax.swing.JMenuItem();
        mnitmUnidades = new javax.swing.JMenuItem();
        mnitmAdicionales = new javax.swing.JMenuItem();
        mnVentas = new javax.swing.JMenu();
        mnitmClientes = new javax.swing.JMenuItem();
        mnitmVenta = new javax.swing.JMenuItem();
        mnitmPagos = new javax.swing.JMenuItem();
        mnObra = new javax.swing.JMenu();
        mnitmAvance = new javax.swing.JMenuItem();
        mnitmEntrega = new javax.swing.JMenuItem();
        mnConsultas = new javax.swing.JMenu();
        mnitmVistaTorres = new javax.swing.JMenuItem();
        mnReportes = new javax.swing.JMenu();
        mnitmReportes = new javax.swing.JMenuItem();
        mnSistema = new javax.swing.JMenu();
        mnitmFecha = new javax.swing.JMenuItem();
        mnitmCerrarSesion = new javax.swing.JMenuItem();
        mnSalir = new javax.swing.JMenu();

        mnitmEmpleados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/empleado.png"))); // NOI18N
        mnitmEmpleados.setText("Empleados");
        mnitmEmpleados.addActionListener(this::mnitmEmpleadosActionPerformed);
        mnMantenimiento.add(mnitmEmpleados);

        mnitmProyectos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/proyecto.png"))); // NOI18N
        mnitmProyectos.setText("Proyectos");
        mnitmProyectos.addActionListener(this::mnitmProyectosActionPerformed);
        mnMantenimiento.add(mnitmProyectos);

        mnitmUnidades.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/unidad.png"))); // NOI18N
        mnitmUnidades.setText("Unidades inmobiliarias");
        mnitmUnidades.addActionListener(this::mnitmUnidadesActionPerformed);
        mnMantenimiento.add(mnitmUnidades);

        mnitmAdicionales.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/adicional.png"))); // NOI18N
        mnitmAdicionales.setText("Adicionales y paquetes");
        mnitmAdicionales.addActionListener(this::mnitmAdicionalesActionPerformed);
        mnMantenimiento.add(mnitmAdicionales);

        mnMantenimiento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/mantenimiento.png"))); // NOI18N
        mnMantenimiento.setText("Mantenimiento");
        menuBar.add(mnMantenimiento);

        mnitmClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cliente.png"))); // NOI18N
        mnitmClientes.setText("Clientes");
        mnitmClientes.addActionListener(this::mnitmClientesActionPerformed);
        mnVentas.add(mnitmClientes);

        mnitmVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/venta.png"))); // NOI18N
        mnitmVenta.setText("Registrar venta (separación)");
        mnitmVenta.addActionListener(this::mnitmVentaActionPerformed);
        mnVentas.add(mnitmVenta);

        mnitmPagos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/pagos.png"))); // NOI18N
        mnitmPagos.setText("Pagos, cronograma y estado de cuenta");
        mnitmPagos.addActionListener(this::mnitmPagosActionPerformed);
        mnVentas.add(mnitmPagos);

        mnVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/venta.png"))); // NOI18N
        mnVentas.setText("Clientes y Ventas");
        menuBar.add(mnVentas);

        mnitmAvance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/obra.png"))); // NOI18N
        mnitmAvance.setText("Avance de obra");
        mnitmAvance.addActionListener(this::mnitmAvanceActionPerformed);
        mnObra.add(mnitmAvance);

        mnitmEntrega.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/entrega.png"))); // NOI18N
        mnitmEntrega.setText("Entrega de unidades y postventa");
        mnitmEntrega.addActionListener(this::mnitmEntregaActionPerformed);
        mnObra.add(mnitmEntrega);

        mnObra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/obra.png"))); // NOI18N
        mnObra.setText("Obra y Postventa");
        menuBar.add(mnObra);

        mnitmVistaTorres.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vista.png"))); // NOI18N
        mnitmVistaTorres.setText("Vista por torre y piso");
        mnitmVistaTorres.addActionListener(this::mnitmVistaTorresActionPerformed);
        mnConsultas.add(mnitmVistaTorres);

        mnConsultas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/consultar.png"))); // NOI18N
        mnConsultas.setText("Consultas");
        menuBar.add(mnConsultas);

        mnitmReportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png"))); // NOI18N
        mnitmReportes.setText("Reportes gerenciales");
        mnitmReportes.addActionListener(this::mnitmReportesActionPerformed);
        mnReportes.add(mnitmReportes);

        mnReportes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reporte.png"))); // NOI18N
        mnReportes.setText("Reportes");
        menuBar.add(mnReportes);

        mnitmFecha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reloj.png"))); // NOI18N
        mnitmFecha.setText("Avanzar fecha del sistema (simulación)");
        mnitmFecha.addActionListener(this::mnitmFechaActionPerformed);
        mnSistema.add(mnitmFecha);

        mnitmCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        mnitmCerrarSesion.setText("Cerrar sesión");
        mnitmCerrarSesion.addActionListener(this::mnitmCerrarSesionActionPerformed);
        mnSistema.add(mnitmCerrarSesion);

        mnSistema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/reloj.png"))); // NOI18N
        mnSistema.setText("Sistema");
        menuBar.add(mnSistema);

        mnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        mnSalir.setText("Salir");
        mnSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnSalirMouseClicked(evt);
            }
        });
        menuBar.add(mnSalir);

        setJMenuBar(menuBar);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: Sistema de Gestión Inmobiliaria :.");
        setPreferredSize(new java.awt.Dimension(1100, 700));
        getContentPane().setLayout(null);

        pnlCabecera.setBackground(new java.awt.Color(15, 30, 60));
        pnlCabecera.setLayout(null);

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/logo.png"))); // NOI18N

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblBienvenida.setForeground(new java.awt.Color(255, 255, 255));
        lblBienvenida.setText("Bienvenido");

        lblFecha.setForeground(new java.awt.Color(255, 215, 130));
        lblFecha.setText("Fecha del sistema");

        pnlTarjetas.setOpaque(false);
        pnlTarjetas.setLayout(null);

        lblTarjeta1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/ref_proyectos.png"))); // NOI18N
        lblTarjeta1.setText("Opción 1");
        lblTarjeta1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTarjeta1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTarjeta1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTarjeta1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        lblTarjeta1.setBackground(new java.awt.Color(255, 255, 255));
        lblTarjeta1.setOpaque(true);
        lblTarjeta1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTarjeta1MouseClicked(evt);
            }
        });

        lblTarjeta2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/ref_ventas.png"))); // NOI18N
        lblTarjeta2.setText("Opción 2");
        lblTarjeta2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTarjeta2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTarjeta2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTarjeta2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        lblTarjeta2.setBackground(new java.awt.Color(255, 255, 255));
        lblTarjeta2.setOpaque(true);
        lblTarjeta2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTarjeta2MouseClicked(evt);
            }
        });

        lblTarjeta3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/ref_obra.png"))); // NOI18N
        lblTarjeta3.setText("Opción 3");
        lblTarjeta3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTarjeta3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTarjeta3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTarjeta3.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        lblTarjeta3.setBackground(new java.awt.Color(255, 255, 255));
        lblTarjeta3.setOpaque(true);
        lblTarjeta3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTarjeta3MouseClicked(evt);
            }
        });

        getContentPane().add(pnlCabecera);
        pnlCabecera.setBounds(0, 0, 2000, 80);
        pnlCabecera.add(lblLogo);
        lblLogo.setBounds(12, 8, 64, 64);
        pnlCabecera.add(lblBienvenida);
        lblBienvenida.setBounds(90, 14, 900, 26);
        pnlCabecera.add(lblFecha);
        lblFecha.setBounds(90, 46, 500, 22);
        getContentPane().add(pnlTarjetas);
        pnlTarjetas.setBounds(40, 160, 1080, 250);
        pnlTarjetas.add(lblTarjeta1);
        lblTarjeta1.setBounds(0, 0, 340, 250);
        pnlTarjetas.add(lblTarjeta2);
        lblTarjeta2.setBounds(370, 0, 340, 250);
        pnlTarjetas.add(lblTarjeta3);
        lblTarjeta3.setBounds(740, 0, 340, 250);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblTarjeta1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTarjeta1MouseClicked
        abrirTarjeta(1);
    }//GEN-LAST:event_lblTarjeta1MouseClicked

    private void lblTarjeta2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTarjeta2MouseClicked
        abrirTarjeta(2);
    }//GEN-LAST:event_lblTarjeta2MouseClicked

    private void lblTarjeta3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTarjeta3MouseClicked
        abrirTarjeta(3);
    }//GEN-LAST:event_lblTarjeta3MouseClicked

    private void mnitmEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmEmpleadosActionPerformed
        abrir(new frmEmpleados(sis));
    }//GEN-LAST:event_mnitmEmpleadosActionPerformed

    private void mnitmProyectosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmProyectosActionPerformed
        abrir(new frmProyectos(sis));
    }//GEN-LAST:event_mnitmProyectosActionPerformed

    private void mnitmUnidadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmUnidadesActionPerformed
        abrir(new frmUnidades(sis));
    }//GEN-LAST:event_mnitmUnidadesActionPerformed

    private void mnitmAdicionalesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmAdicionalesActionPerformed
        abrir(new frmAdicionales(sis));
    }//GEN-LAST:event_mnitmAdicionalesActionPerformed

    private void mnitmClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmClientesActionPerformed
        abrir(new frmClientes(sis));
    }//GEN-LAST:event_mnitmClientesActionPerformed

    private void mnitmVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmVentaActionPerformed
        abrir(new frmVentas(sis));
    }//GEN-LAST:event_mnitmVentaActionPerformed

    private void mnitmPagosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmPagosActionPerformed
        abrir(new frmPagos(sis));
    }//GEN-LAST:event_mnitmPagosActionPerformed

    private void mnitmAvanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmAvanceActionPerformed
        abrir(new frmAvanceObra(sis));
    }//GEN-LAST:event_mnitmAvanceActionPerformed

    private void mnitmEntregaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmEntregaActionPerformed
        abrir(new frmEntrega(sis));
    }//GEN-LAST:event_mnitmEntregaActionPerformed

    private void mnitmVistaTorresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmVistaTorresActionPerformed
        abrir(new frmVistaTorres(sis));
    }//GEN-LAST:event_mnitmVistaTorresActionPerformed

    private void mnitmReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmReportesActionPerformed
        abrir(new frmReportes(sis));
    }//GEN-LAST:event_mnitmReportesActionPerformed

    private void mnitmFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmFechaActionPerformed
        avanzarFecha();
    }//GEN-LAST:event_mnitmFechaActionPerformed

    private void mnitmCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnitmCerrarSesionActionPerformed
        cerrarSesion();
    }//GEN-LAST:event_mnitmCerrarSesionActionPerformed

    private void mnSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnSalirMouseClicked
        salir();
    }//GEN-LAST:event_mnSalirMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblTarjeta1;
    private javax.swing.JLabel lblTarjeta2;
    private javax.swing.JLabel lblTarjeta3;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu mnConsultas;
    private javax.swing.JMenuItem mnitmAdicionales;
    private javax.swing.JMenuItem mnitmAvance;
    private javax.swing.JMenuItem mnitmCerrarSesion;
    private javax.swing.JMenuItem mnitmClientes;
    private javax.swing.JMenuItem mnitmEmpleados;
    private javax.swing.JMenuItem mnitmEntrega;
    private javax.swing.JMenuItem mnitmFecha;
    private javax.swing.JMenuItem mnitmPagos;
    private javax.swing.JMenuItem mnitmProyectos;
    private javax.swing.JMenuItem mnitmReportes;
    private javax.swing.JMenuItem mnitmUnidades;
    private javax.swing.JMenuItem mnitmVenta;
    private javax.swing.JMenuItem mnitmVistaTorres;
    private javax.swing.JMenu mnMantenimiento;
    private javax.swing.JMenu mnObra;
    private javax.swing.JMenu mnReportes;
    private javax.swing.JMenu mnSalir;
    private javax.swing.JMenu mnSistema;
    private javax.swing.JMenu mnVentas;
    private javax.swing.JPanel pnlCabecera;
    private javax.swing.JPanel pnlTarjetas;
    // End of variables declaration//GEN-END:variables
}
