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
public class Observacion {
    private int id;
    private int nroContrato;
    private String descripcion;
    private String ingeniero;
    private LocalDate fechaRegistro;
    private boolean cerrada;
    private LocalDate fechaCierre;

    public Observacion(int id, int nroContrato, String descripcion, String ingeniero, LocalDate fechaRegistro) {
        this.id = id;
        this.nroContrato = nroContrato;
        this.descripcion = descripcion;
        this.ingeniero = ingeniero;
        this.fechaRegistro = fechaRegistro;
    }

    
    public int getId() { return id; }
    public int getNroContrato() { return nroContrato; }
    public String getDescripcion() { return descripcion; }
    public String getIngeniero() { return ingeniero; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public boolean isCerrada() { return cerrada; }
    public LocalDate getFechaCierre() { return fechaCierre; }
    public void cerrar(LocalDate fecha) { this.cerrada = true; this.fechaCierre = fecha; }
}
