package utilitario;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Utilidades de interfaz grafica compartidas por todas las ventanas. */
public class Ui {

    public static ImageIcon icono(String nombre) {
        java.net.URL url = Ui.class.getResource("/imagenes/" + nombre);
        return url == null ? null : new ImageIcon(url);
    }

    public static JButton boton(String texto, String icono) {
        JButton b = new JButton(texto, icono(icono));
        b.setFocusable(false);
        return b;
    }

    public static JTable tabla(String... columnas) {
        DefaultTableModel m = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable t = new JTable(m);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setRowHeight(22);
        t.getTableHeader().setReorderingAllowed(false);
        return t;
    }

    /** Asigna a la tabla un modelo no editable con las columnas indicadas. */
    public static void configurarTabla(JTable t, String... columnas) {
        DefaultTableModel m = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        t.setModel(m);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setRowHeight(22);
        t.getTableHeader().setReorderingAllowed(false);
    }

    public static DefaultTableModel modelo(JTable t) { return (DefaultTableModel) t.getModel(); }

    public static JScrollPane scroll(JComponent c, int ancho, int alto) {
        JScrollPane sp = new JScrollPane(c);
        sp.setPreferredSize(new Dimension(ancho, alto));
        return sp;
    }

    /** Panel de formulario con etiquetas a la izquierda y campos a la derecha. */
    public static JPanel formulario(String[] etiquetas, JComponent[] campos) {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 6, 3, 6);
        g.anchor = GridBagConstraints.WEST;
        for (int i = 0; i < etiquetas.length; i++) {
            g.gridx = 0; g.gridy = i; g.weightx = 0; g.fill = GridBagConstraints.NONE;
            p.add(new JLabel(etiquetas[i]), g);
            g.gridx = 1; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL;
            p.add(campos[i], g);
        }
        return p;
    }

    public static void info(Component padre, String msg) {
        JOptionPane.showMessageDialog(padre, msg, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void error(Component padre, String msg) {
        JOptionPane.showMessageDialog(padre, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static boolean confirmar(Component padre, String msg) {
        return JOptionPane.showConfirmDialog(padre, msg, "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public static String texto(JTextField t, String campo) {
        String s = t.getText().trim();
        if (s.isEmpty()) throw new IllegalArgumentException("El campo \"" + campo + "\" es obligatorio.");
        return s;
    }

    public static double decimal(JTextField t, String campo) {
        String s = texto(t, campo).replace(",", "");
        try {
            double d = Double.parseDouble(s);
            if (d < 0) throw new IllegalArgumentException("El campo \"" + campo + "\" no puede ser negativo.");
            return d;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo \"" + campo + "\" debe ser numérico.");
        }
    }

    public static int entero(JTextField t, String campo) {
        String s = texto(t, campo);
        try {
            int n = Integer.parseInt(s);
            if (n < 0) throw new IllegalArgumentException("El campo \"" + campo + "\" no puede ser negativo.");
            return n;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo \"" + campo + "\" debe ser un número entero.");
        }
    }

    public static String soloDigitos(JTextField t, String campo, int largo) {
        String s = texto(t, campo);
        if (!s.matches("\\d{" + largo + "}"))
            throw new IllegalArgumentException("El campo \"" + campo + "\" debe tener exactamente " + largo + " dígitos.");
        return s;
    }

    public static String money(double v) { return String.format("S/ %,.2f", v); }
}
