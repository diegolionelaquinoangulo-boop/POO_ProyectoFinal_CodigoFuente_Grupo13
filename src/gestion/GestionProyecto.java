/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Proyecto;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionProyecto {
    private Proyecto[] proyectos = new Proyecto[5];
    private int total = 0;

    
    public String registrar(Proyecto p) {
        if (buscar(p.getCodigo()) != null) return "Ya existe un proyecto con el código " + p.getCodigo() + ".";
        if (total == proyectos.length) proyectos = Arrays.copyOf(proyectos, total * 2);
        proyectos[total++] = p;
        return null;
    }

    public String actualizar(Proyecto datos) {
        Proyecto p = buscar(datos.getCodigo());
        if (p == null) return "No existe el proyecto " + datos.getCodigo() + ".";
        p.setNombre(datos.getNombre());
        p.setDireccion(datos.getDireccion());
        p.setDistrito(datos.getDistrito());
        p.setTorres(datos.getTorres());
        p.setPisos(datos.getPisos());
        p.setFechaEntrega(datos.getFechaEntrega());
        return null;
    }

    public void eliminar(String codigo) {
        for (int i = 0; i < total; i++) {
            if (proyectos[i].getCodigo().equals(codigo)) {
                for (int j = i; j < total - 1; j++) proyectos[j] = proyectos[j + 1];
                proyectos[--total] = null;
                return;
            }
        }
    }

    public Proyecto buscar(String codigo) {
        for (int i = 0; i < total; i++) if (proyectos[i].getCodigo().equalsIgnoreCase(codigo)) return proyectos[i];
        return null;
    }

    public Proyecto[] obtenerProyectos() { return Arrays.copyOf(proyectos, total); }
    public int obtenerTotal() { return total; }
}
