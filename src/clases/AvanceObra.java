/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class AvanceObra {
    public static final String[] PARTIDAS = {"Estructuras", "Albañilería", "Instalaciones", "Acabados"};
    public static final double[] PESOS = {0.35, 0.25, 0.20, 0.20};

    private String codProyecto;
    private String torre;
    private double[] porcentajes = new double[4];

    public AvanceObra(String codProyecto, String torre) {
        this.codProyecto = codProyecto;
        this.torre = torre;
        
    }

    public double getPonderado() {
        double t = 0;
        for (int i = 0; i < 4; i++) t += porcentajes[i] * PESOS[i];
        return t;
    }

    public String getCodProyecto() { return codProyecto; }
    public String getTorre() { return torre; }
    public double getPorcentaje(int partida) { return porcentajes[partida]; }
    public void setPorcentaje(int partida, double v) { porcentajes[partida] = v; }
}
