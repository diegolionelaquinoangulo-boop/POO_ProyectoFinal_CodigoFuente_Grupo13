/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Unidad;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionUnidad {
    private Unidad[] unidades = new Unidad[50];
    private int total = 0;

    

    public String registrar(Unidad u) {
        if (buscar(u.getCodProyecto(), u.getCodigo()) != null)
            return "Ya existe la unidad " + u.getCodigo() + " en el proyecto " + u.getCodProyecto() + ".";
        if (total == unidades.length) unidades = Arrays.copyOf(unidades, total * 2);
        unidades[total++] = u;
        return null;
    }

    /** Reemplaza la unidad (permite cambiar de tipo: Flat, Duplex, Penthouse). */
    public String reemplazar(Unidad nueva) {
        for (int i = 0; i < total; i++) {
            if (unidades[i].getCodProyecto().equals(nueva.getCodProyecto()) && unidades[i].getCodigo().equals(nueva.getCodigo())) {
                unidades[i] = nueva;
                return null;
            }
        }
        return "No existe la unidad " + nueva.getCodigo() + ".";
    }

    public void eliminar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++) {
            if (unidades[i].getCodProyecto().equals(codProyecto) && unidades[i].getCodigo().equals(codigo)) {
                for (int j = i; j < total - 1; j++) unidades[j] = unidades[j + 1];
                unidades[--total] = null;
                return;
            }
        }
    }

    public Unidad buscar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++)
            if (unidades[i].getCodProyecto().equals(codProyecto) && unidades[i].getCodigo().equalsIgnoreCase(codigo)) return unidades[i];
        return null;
    }

    public Unidad[] obtenerUnidades() { return Arrays.copyOf(unidades, total); }

    public Unidad[] porProyecto(String codProyecto) {
        Unidad[] r = new Unidad[total];
        int n = 0;
        for (int i = 0; i < total; i++) if (unidades[i].getCodProyecto().equals(codProyecto)) r[n++] = unidades[i];
        return Arrays.copyOf(r, n);
    }

    public Unidad[] porTorre(String codProyecto, String torre) {
        Unidad[] r = new Unidad[total];
        int n = 0;
        for (int i = 0; i < total; i++)
            if (unidades[i].getCodProyecto().equals(codProyecto) && unidades[i].getTorre().equals(torre)) r[n++] = unidades[i];
        return Arrays.copyOf(r, n);
    }

    public int obtenerTotal() { return total; }
}
