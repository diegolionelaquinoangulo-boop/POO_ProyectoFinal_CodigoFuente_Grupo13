/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Adicional;
import java.util.Arrays;



/**
 *
 * @author Usuario
 */
public class GestionAdicional {
    private Adicional[] adicionales = new Adicional[20];
    private int total = 0;

    public String registrar(Adicional a) {
        if (buscar(a.getCodProyecto(), a.getCodigo()) != null)
            return "Ya existe el adicional " + a.getCodigo() + " en el proyecto " + a.getCodProyecto() + ".";
        if (total == adicionales.length) adicionales = Arrays.copyOf(adicionales, total * 2);
        adicionales[total++] = a;
        return null;
    }

    public String actualizar(Adicional datos) {
        Adicional a = buscar(datos.getCodProyecto(), datos.getCodigo());
        if (a == null) return "No existe el adicional " + datos.getCodigo() + ".";
        a.setNombre(datos.getNombre());
        a.setPrecio(datos.getPrecio());
        a.setCantidad(datos.getCantidad());
        return null;
    }

    public void eliminar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++) {
            if (adicionales[i].getCodProyecto().equals(codProyecto) && adicionales[i].getCodigo().equals(codigo)) {
                for (int j = i; j < total - 1; j++) adicionales[j] = adicionales[j + 1];
                adicionales[--total] = null;
                return;
            }
        }
    }

    public Adicional buscar(String codProyecto, String codigo) {
        for (int i = 0; i < total; i++)
            if (adicionales[i].getCodProyecto().equals(codProyecto) && adicionales[i].getCodigo().equalsIgnoreCase(codigo)) return adicionales[i];
        return null;
    }

    public Adicional[] porProyecto(String codProyecto) {
        Adicional[] r = new Adicional[total];
        int n = 0;
        for (int i = 0; i < total; i++) if (adicionales[i].getCodProyecto().equals(codProyecto)) r[n++] = adicionales[i];
        return Arrays.copyOf(r, n);
    }

    public int obtenerTotal() { return total; }
}
