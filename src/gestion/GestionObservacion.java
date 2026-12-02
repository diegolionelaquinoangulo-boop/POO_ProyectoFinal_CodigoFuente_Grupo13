/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Observacion;
import java.time.LocalDate;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionObservacion {
    private Observacion[] observaciones = new Observacion[10];
    private int total = 0;
    private int correlativo = 1;

    public Observacion registrar(int nroContrato, String descripcion, String ingeniero, LocalDate fecha) {
        if (total == observaciones.length) observaciones = Arrays.copyOf(observaciones, total * 2);
        Observacion o = new Observacion(correlativo++, nroContrato, descripcion, ingeniero, fecha);
        observaciones[total++] = o;
        return o;
        
    }

    public Observacion buscar(int id) {
        for (int i = 0; i < total; i++) if (observaciones[i].getId() == id) return observaciones[i];
        return null;
    }

    public Observacion[] obtenerObservaciones() { return Arrays.copyOf(observaciones, total); }
    public int obtenerTotal() { return total; }
}
