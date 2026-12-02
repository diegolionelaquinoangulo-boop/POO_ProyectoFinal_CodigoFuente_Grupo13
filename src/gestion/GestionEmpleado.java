/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Empleado;
import clases.Usuario;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionEmpleado {
    private Empleado[] empleados = new Empleado[10];
    private int total = 0;

    public GestionEmpleado() {
        registrar(new Empleado("10000001", "Ana", "Torres Rojas", "admin", "123456", Usuario.ADMIN, "", ""));
        registrar(new Empleado("10000002", "Carlos", "Quispe Lara", "asesor1", "111111", Usuario.ASESOR, "", ""));
        registrar(new Empleado("10000003", "María", "Salazar Vega", "asesor2", "222222", Usuario.ASESOR, "", ""));
        registrar(new Empleado("10000004", "Jorge", "Mendoza Ruiz", "ing1", "333333", Usuario.INGENIERO, "CIP-120345", "P01"));
        registrar(new Empleado("10000005", "Lucía", "Paredes Díaz", "ing2", "444444", Usuario.INGENIERO, "CIP-098765", "P02"));
    }

    public String registrar(Empleado e) {
        if (buscarPorDni(e.getDni()) != null) return "Ya existe un empleado con el DNI " + e.getDni() + ".";
        if (buscarPorUsuario(e.getUsuario()) != null) return "El usuario \"" + e.getUsuario() + "\" ya está en uso.";
        if (total == empleados.length) empleados = Arrays.copyOf(empleados, total * 2);
        empleados[total++] = e;
        return null;
    }

    public String actualizar(Empleado datos) {
        Empleado e = buscarPorDni(datos.getDni());
        if (e == null) return "No existe el empleado con DNI " + datos.getDni() + ".";
        Empleado otro = buscarPorUsuario(datos.getUsuario());
        if (otro != null && otro != e) return "El usuario \"" + datos.getUsuario() + "\" ya está en uso.";
        e.setNombres(datos.getNombres());
        e.setApellidos(datos.getApellidos());
        e.setUsuario(datos.getUsuario());
        e.setClave(datos.getClave());
        e.setRol(datos.getRol());
        e.setCip(datos.getCip());
        e.setCodProyecto(datos.getCodProyecto());
        return null;
    }

    public String eliminar(String dni, Empleado sesion) {
        if (sesion != null && sesion.getDni().equals(dni)) return "No puede eliminar al empleado con el que inició sesión.";
        for (int i = 0; i < total; i++) {
            if (empleados[i].getDni().equals(dni)) {
                for (int j = i; j < total - 1; j++) empleados[j] = empleados[j + 1];
                empleados[--total] = null;
                return null;
            }
        }
        return "No existe el empleado con DNI " + dni + ".";
    }

    public Empleado buscarPorDni(String dni) {
        for (int i = 0; i < total; i++) if (empleados[i].getDni().equals(dni)) return empleados[i];
        return null;
    }

    public Empleado buscarPorUsuario(String usuario) {
        for (int i = 0; i < total; i++) if (empleados[i].getUsuario().equalsIgnoreCase(usuario)) return empleados[i];
        return null;
    }

    public Empleado validarLogin(String usuario, String clave) {
        for (int i = 0; i < total; i++)
            if (empleados[i].getUsuario().equals(usuario) && empleados[i].getClave().equals(clave)) return empleados[i];
        return null;
    }

    public Empleado[] obtenerEmpleados() { return Arrays.copyOf(empleados, total); }
    public int obtenerTotal() { return total; }
}

