/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Paquete {
    private String codigo;
    private String codProyecto;
    private String nombre;
    private String[] codAdicionales;
    private double precioPromo;

    
    public Paquete(String codigo, String codProyecto, String nombre, String[] codAdicionales, double precioPromo) {
        this.codigo = codigo;
        this.codProyecto = codProyecto;
        this.nombre = nombre;
        this.codAdicionales = codAdicionales;
        this.precioPromo = precioPromo;
    }

    public String getCodigo() { return codigo; }
    public String getCodProyecto() { return codProyecto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String[] getCodAdicionales() { return codAdicionales; }
    public void setCodAdicionales(String[] codAdicionales) { this.codAdicionales = codAdicionales; }
    public double getPrecioPromo() { return precioPromo; }
    public void setPrecioPromo(double precioPromo) { this.precioPromo = precioPromo; }

    public int cantidadDe(String codAdicional) {
        int n = 0;
        for (String c : codAdicionales) if (c.equals(codAdicional)) n++;
        return n;
    }

    @Override
    public String toString() { return nombre + " (S/ " + String.format("%,.2f", precioPromo) + ")"; }
}
