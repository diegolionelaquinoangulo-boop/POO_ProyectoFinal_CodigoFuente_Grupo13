/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.AvanceObra;
import clases.RegistroAvance;
import java.time.LocalDate;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionAvance {
    private AvanceObra[] avances = new AvanceObra[10];
    private int totalAvances = 0;
    private RegistroAvance[] registros = new RegistroAvance[20];
    private int totalRegistros = 0;

    public AvanceObra obtener(String codProyecto, String torre) {
        for (int i = 0; i < totalAvances; i++)
            if (avances[i].getCodProyecto().equals(codProyecto) && avances[i].getTorre().equals(torre)) return avances[i];
        if (totalAvances == avances.length) avances = Arrays.copyOf(avances, totalAvances * 2);
        AvanceObra a = new AvanceObra(codProyecto, torre);
        avances[totalAvances++] = a;
        return a;
    }

    public String registrar(String ingeniero, String codProyecto, String torre, int partida, double porcentaje, LocalDate fecha) {
        if (porcentaje < 0 || porcentaje > 100) return "El porcentaje debe estar entre 0 y 100.";
        AvanceObra a = obtener(codProyecto, torre);
        if (porcentaje < a.getPorcentaje(partida))
            return "El avance de " + AvanceObra.PARTIDAS[partida] + " no puede disminuir (actual: " + a.getPorcentaje(partida) + "%).";
        a.setPorcentaje(partida, porcentaje);
        if (totalRegistros == registros.length) registros = Arrays.copyOf(registros, totalRegistros * 2);
        registros[totalRegistros++] = new RegistroAvance(ingeniero, codProyecto, torre, partida, porcentaje, fecha);
        return null;
    }

    public double ponderadoTorre(String codProyecto, String torre) { return obtener(codProyecto, torre).getPonderado(); }

    public RegistroAvance[] obtenerRegistros() { return Arrays.copyOf(registros, totalRegistros); }
}
