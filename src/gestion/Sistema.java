/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Adicional;
import clases.AvanceObra;
import clases.Cliente;
import clases.Empleado;
import clases.Paquete;
import clases.Proyecto;
import clases.Unidad;
import java.time.LocalDate;

/**
 *
 * @author Usuario
 */
public class Sistema {
    public final GestionEmpleado empleados = new GestionEmpleado();
    public final GestionProyecto proyectos = new GestionProyecto();
    public final GestionUnidad unidades = new GestionUnidad();
    public final GestionCliente clientes = new GestionCliente();
    public final GestionAdicional adicionales = new GestionAdicional();
    public final GestionPaquete paquetes = new GestionPaquete();
    public final GestionComprobante comprobantes = new GestionComprobante();
    public final GestionAvance avances = new GestionAvance();
    public final GestionObservacion observaciones = new GestionObservacion();
    public final GestionVenta ventas = new GestionVenta(this);

    public Empleado sesion;

    private LocalDate hoy = LocalDate.now();

    public Sistema() { cargarDatosIniciales(); }

    public LocalDate getHoy() { return hoy; }

    public void avanzarDias(int dias) {
        hoy = hoy.plusDays(dias);
        ventas.actualizarVencimientos();
    }

    private void cargarDatosIniciales() {
        Proyecto p1 = new Proyecto("P01", "Condominio Jardines de Surco", "Av. Primavera 1450", "Santiago de Surco", 2, 6, hoy.plusMonths(14));
        Proyecto p2 = new Proyecto("P02", "Residencial Torres del Mar", "Av. La Marina 2380", "San Miguel", 2, 8, hoy.plusMonths(20));
        proyectos.registrar(p1);
        proyectos.registrar(p2);
        generarUnidades(p1, 6200);
        generarUnidades(p2, 5400);

        for (Proyecto p : new Proyecto[]{p1, p2}) {
            String c = p.getCodigo();
            adicionales.registrar(new Adicional("EST", c, "Estacionamiento", 35000, 10));
            adicionales.registrar(new Adicional("DEP", c, "Depósito", 8000, 8));
            adicionales.registrar(new Adicional("COC", c, "Cocina equipada", 12000, 20));
            adicionales.registrar(new Adicional("CLO", c, "Closets", 6000, 20));
            adicionales.registrar(new Adicional("POR", c, "Mejora de pisos a porcelanato", 9000, 20));
            paquetes.registrar(new Paquete("PFE", c, "Pack Full Equipado", new String[]{"COC", "CLO", "POR"}, 24000));
            paquetes.registrar(new Paquete("PFA", c, "Pack Familia", new String[]{"EST", "EST", "DEP"}, 75000));
        }

        clientes.registrar(Cliente.crear("Contado", "40000001", "Luis", "Ramos Castro", "Soltero", "", "", "987654321", "luis.ramos@mail.com", 18000));
        clientes.registrar(Cliente.crear("Crédito Hipotecario", "40000002", "Patricia", "Gómez León", "Casado", "40000012", "Raúl Torres Vidal", "955123456", "patricia.gomez@mail.com", 14000));
        clientes.registrar(Cliente.crear("Crédito Mivivienda", "40000003", "Roberto", "Chávez Ibarra", "Conviviente", "40000013", "Elena Soto Paz", "944321987", "roberto.chavez@mail.com", 9000));

        avances.registrar("ing1", "P01", "A", 0, 80, hoy);
        avances.registrar("ing1", "P01", "A", 1, 50, hoy);
        avances.registrar("ing1", "P01", "A", 2, 30, hoy);
        avances.registrar("ing1", "P01", "A", 3, 10, hoy);
        avances.registrar("ing2", "P02", "A", 0, 40, hoy);
        avances.registrar("ing2", "P02", "A", 1, 20, hoy);
    }

    private void generarUnidades(Proyecto p, double precioM2) {
        for (int t = 1; t <= p.getTorres(); t++) {
            String torre = Proyecto.nombreTorre(t);
            for (int piso = 1; piso <= p.getPisos(); piso++) {
                for (int k = 1; k <= 4; k++) {
                    String codigo = torre + piso + String.format("%02d", k);
                    String tipo = piso == p.getPisos() ? "Penthouse" : (k == 4 && piso >= 2 ? "Dúplex" : "Flat");
                    double techada = tipo.equals("Flat") ? 55 + k * 8 : tipo.equals("Dúplex") ? 95 : 135;
                    double libre = tipo.equals("Flat") ? (k == 1 ? 6 : 0) : tipo.equals("Dúplex") ? 18 : 45;
                    int dorm = tipo.equals("Flat") ? (k <= 2 ? 2 : 3) : tipo.equals("Dúplex") ? 3 : 4;
                    String vista = k % 2 == 1 ? "Exterior" : "Interior";
                    unidades.registrar(Unidad.crear(tipo, codigo, p.getCodigo(), torre, piso, techada, libre, dorm, vista, precioM2, Unidad.DISPONIBLE));
                }
            }
        }
    }
}
