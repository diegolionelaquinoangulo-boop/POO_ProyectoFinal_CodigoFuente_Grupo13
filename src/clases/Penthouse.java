/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Penthouse extends Unidad {
    public static final double PREMIUM_VISTA_EXTERIOR = 0.12;
    public static final double PREMIUM_VISTA_INTERIOR = 0.06;
    public static final double FACTOR_AZOTEA = 0.8;

    
    public Penthouse(String codigo, String codProyecto, String torre, int piso, double areaTechada,
                     double areaLibre, int dormitorios, String vista, double precioM2, String estado) {
        super(codigo, codProyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, estado);
    }

    @Override
    public double calcularPrecio() {
        double premium = vista.equals("Exterior") ? PREMIUM_VISTA_EXTERIOR : PREMIUM_VISTA_INTERIOR;
        double interior = areaTechada * precioM2 * (1 + premium);
        double azotea = areaLibre * precioM2 * FACTOR_AZOTEA;
        return interior + azotea;
    }

    @Override
    public String getTipo() { return "Penthouse"; }
}
