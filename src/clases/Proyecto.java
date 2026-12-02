/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

/**
 *
 * @author Usuario
 */
public class Proyecto {
    private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int torres;
    private int pisos;
    private LocalDate fechaEntrega;

    public Proyecto(String codigo, String nombre, String direccion, String distrito,
                    int torres, int pisos, LocalDate fechaEntrega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.torres = torres;
        this.pisos = pisos;
        this.fechaEntrega = fechaEntrega;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }
    public int getTorres() { return torres; }
    public void setTorres(int torres) { this.torres = torres; }
    public int getPisos() { return pisos; }
    public void setPisos(int pisos) { this.pisos = pisos; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }

    /** Nombre de la torre (A, B, C...) segun su numero (1, 2, 3...). */
    public static String nombreTorre(int n) { return String.valueOf((char) ('A' + n - 1)); }

    @Override
    public String toString() { return codigo + " - " + nombre; }
}

