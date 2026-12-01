package utilitario;

import java.awt.Graphics;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;

/** Escritorio con imagen de fondo escalada al tamano de la ventana. */
public class EscritorioPersonalizado extends JDesktopPane {
    private final Image fondo;

    public EscritorioPersonalizado(String rutaImagen) {
        java.net.URL url = getClass().getResource(rutaImagen);
        fondo = url == null ? null : new ImageIcon(url).getImage();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fondo != null) g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }
}
