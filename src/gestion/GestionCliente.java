/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Cliente;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionCliente {
    private Cliente[] clientes = new Cliente[10];
    private int total = 0;

    public String registrar(Cliente c) {
        if (buscar(c.getDni()) != null) return "Ya existe un cliente con el DNI " + c.getDni() + ".";
        if (total == clientes.length) clientes = Arrays.copyOf(clientes, total * 2);
        clientes[total++] = c;
        return null;
    }

    public String reemplazar(Cliente nuevo) {
        for (int i = 0; i < total; i++) {
            if (clientes[i].getDni().equals(nuevo.getDni())) {
                clientes[i] = nuevo;
                return null;
            }
        }
        return "No existe el cliente con DNI " + nuevo.getDni() + ".";
    }

    public void eliminar(String dni) {
        for (int i = 0; i < total; i++) {
            if (clientes[i].getDni().equals(dni)) {
                for (int j = i; j < total - 1; j++) clientes[j] = clientes[j + 1];
                clientes[--total] = null;
                return;
            }
        }
    }

    public Cliente buscar(String dni) {
        for (int i = 0; i < total; i++) if (clientes[i].getDni().equals(dni)) return clientes[i];
        return null;
    }

    public Cliente[] obtenerClientes() { return Arrays.copyOf(clientes, total); }
    public int obtenerTotal() { return total; }
}

