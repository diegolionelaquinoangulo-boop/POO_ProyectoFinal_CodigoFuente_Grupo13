/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Adicional {
    private String codigo;
    private String codProyecto;
    private String nombre;
    private double precio;
    private int cantidad; // cantidad disponible


    
    public Adicional(String codigo, String codProyecto, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.codProyecto = codProyecto;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getCodProyecto() { return codProyecto; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() { return codigo + " - " + nombre; }
}
