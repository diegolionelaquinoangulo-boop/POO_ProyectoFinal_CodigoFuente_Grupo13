/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Paquete;
import java.util.Arrays;



/**
 *
 * @author Usuario
 */
public class GestionPaquete {
    private Paquete[] paquetes = new Paquete[10];
    private int total = 0;

    public String registrar(Paquete p) {
        if (buscar(p.getCodProyecto(), p.getCodigo()) != null)
            return "Ya existe el paquete " + p.getCodigo() + " en el proyecto " + p.getCodProyecto() + ".";
        if (total == paquetes.length) paquetes = Arrays.copyOf(paquetes, total * 2);
        paquetes[total++] = p;
        return null;
    }

    public String actualizar(Paquete datos) {
        Paquete p = buscar(datos.getCodProyecto(), datos.getCodigo());
        if (p == null) return "No existe el paquete " + datos.getCodigo() + ".";
        p.setNombre(datos.getNombre());
        p.setCodAdicionales(datos.getCodAdicionales());
        p.setPrecioPromo(datos.getPrecioPromo());
        return null;
    }

    public void eliminar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++) {
            if (paquetes[i].getCodProyecto().equals(codProyecto) && paquetes[i].getCodigo().equals(codigo)) {
                for (int j = i; j < total - 1; j++) paquetes[j] = paquetes[j + 1];
                paquetes[--total] = null;
                return;
            }
        }
    }

    public Paquete buscar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++)
            if (paquetes[i].getCodProyecto().equals(codProyecto) && paquetes[i].getCodigo().equalsIgnoreCase(codigo)) return paquetes[i];
        return null;
    }

    public Paquete[] porProyecto(String codProyecto) {
        Paquete[] r = new Paquete[total];
        int n = 0;
        for (int i = 0; i < total; i++) if (paquetes[i].getCodProyecto().equals(codProyecto)) r[n++] = paquetes[i];
        return Arrays.copyOf(r, n);
    }

    public boolean usaAdicional(String codProyecto, String codAdicional) {
        for (int i = 0; i < total; i++)
            if (paquetes[i].getCodProyecto().equals(codProyecto) && paquetes[i].cantidadDe(codAdicional) > 0) return true;
        return false;
    }

    public int obtenerTotal() { return total; }
}
