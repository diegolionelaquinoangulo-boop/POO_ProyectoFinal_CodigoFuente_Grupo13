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
public class RegistroAvance {
    private String ingeniero;
    private String codProyecto;
    private String torre;
    private int partida;
    private double porcentaje;
    private LocalDate fecha;

    public RegistroAvance(String ingeniero, String codProyecto, String torre, int partida, double porcentaje, LocalDate fecha) {
        this.ingeniero = ingeniero;
        this.codProyecto = codProyecto;
        this.torre = torre;
        this.partida = partida;
        this.porcentaje = porcentaje;
        this.fecha = fecha;
    }

    public String getIngeniero() { return ingeniero; }
    public String getCodProyecto() { return codProyecto; }
    public String getTorre() { return torre; }
    public int getPartida() { return partida; }
    public double getPorcentaje() { return porcentaje; }
    public LocalDate getFecha() { return fecha; }
}

