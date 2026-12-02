/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Duplex extends Unidad {
    
    public static final double FACTOR_TERRAZA = 0.5;

    public Duplex(String codigo, String codProyecto, String torre, int piso, double areaTechada,
                  double areaLibre, int dormitorios, String vista, double precioM2, String estado) {
        super(codigo, codProyecto, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioM2, estado);
    }

    @Override
    public double calcularPrecio() {
        return areaTechada * precioM2 + areaLibre * precioM2 * FACTOR_TERRAZA;
    }

    @Override
    public String getTipo() { return "Dúplex"; }
}
