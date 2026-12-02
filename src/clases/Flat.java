/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Flat extends Unidad {
    public static final double RECARGO_POR_PISO = 0.01;

    public Flat(String codigo, String codProyecto, String torre, int piso, double areaTechada,
                double areaLibre, int dormitorios, String vista, double precioM2, String estado) {
        super(codigo, codProyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, estado);
    }
    

    @Override
    public double calcularPrecio() {
        double base = areaTechada * precioM2 + areaLibre * precioM2;
        int pisosConRecargo = piso >= 5 ? piso - 4 : 0;
        return base * (1 + RECARGO_POR_PISO * pisosConRecargo);
    }

    @Override
    public String getTipo() { return "Flat"; }
}
