package gui;

import clases.Empleado;
import gestion.Sistema;
import javax.swing.UIManager;
import utilitario.Ui;

public class frmLogin extends javax.swing.JFrame {

    private final Sistema sis;

    public frmLogin(Sistema sis) {
        this.sis = sis;
        initComponents();
        setIconImage(Ui.icono("logo.png").getImage());
        setLocationRelativeTo(null);
    }

    /** Valida usuario y contraseña (RF09) y abre el menú principal según el rol. */
    private void validarAcceso() {
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtContrasenia.getPassword());
        if (usuario.isEmpty() || clave.isEmpty()) {
            Ui.error(this, "Ingrese su usuario y contraseña.");
            return;
        }
        Empleado e = sis.empleados.validarLogin(usuario, clave);
        if (e == null) {
            Ui.error(this, "Acceso denegado: usuario o contraseña incorrectos.");
            txtContrasenia.setText("");
            txtContrasenia.requestFocus();
            return;
        }
        sis.sesion = e;
        new frmPrincipal(sis).setVisible(true);
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFondo = new javax.swing.JLabel();
        lblImagen = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblContrasenia = new javax.swing.JLabel();
        txtContrasenia = new javax.swing.JPasswordField();
        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle(".: Autenticación de Usuario :.");
        setPreferredSize(new java.awt.Dimension(620, 420));
        getContentPane().setLayout(null);

        lblFondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_login.jpg"))); // NOI18N

        lblImagen.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/llaves.png"))); // NOI18N

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitulo.setText("Constructora e Inmobiliaria");
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblSubtitulo.setText("Sistema de Gestión de Condominios");
        lblSubtitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblUsuario.setText("Usuario");


        lblContrasenia.setText("Contraseña");

        txtContrasenia.addActionListener(this::txtContraseniaActionPerformed);

        btnAceptar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/vcsnormal.png"))); // NOI18N
        btnAceptar.setText("Aceptar");
        btnAceptar.addActionListener(this::btnAceptarActionPerformed);

        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/cerrar.png"))); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        getContentPane().add(lblFondo);
        lblFondo.setBounds(0, 0, 260, 380);
        getContentPane().add(lblImagen);
        lblImagen.setBounds(381, 20, 110, 110);
        getContentPane().add(lblTitulo);
        lblTitulo.setBounds(270, 140, 340, 24);
        getContentPane().add(lblSubtitulo);
        lblSubtitulo.setBounds(270, 166, 340, 20);
        getContentPane().add(lblUsuario);
        lblUsuario.setBounds(290, 210, 80, 22);
        getContentPane().add(txtUsuario);
        txtUsuario.setBounds(375, 208, 200, 26);
        getContentPane().add(lblContrasenia);
        lblContrasenia.setBounds(290, 246, 80, 22);
        getContentPane().add(txtContrasenia);
        txtContrasenia.setBounds(375, 244, 200, 26);
        getContentPane().add(btnAceptar);
        btnAceptar.setBounds(300, 300, 130, 34);
        getContentPane().add(btnCancelar);
        btnCancelar.setBounds(445, 300, 130, 34);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtContraseniaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtContraseniaActionPerformed
        validarAcceso();
    }//GEN-LAST:event_txtContraseniaActionPerformed

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        validarAcceso();
    }//GEN-LAST:event_btnAceptarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCancelarActionPerformed

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            // se usa el aspecto por defecto
        }
        java.awt.EventQueue.invokeLater(() -> new frmLogin(new Sistema()).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JLabel lblContrasenia;
    private javax.swing.JLabel lblFondo;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPasswordField txtContrasenia;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
