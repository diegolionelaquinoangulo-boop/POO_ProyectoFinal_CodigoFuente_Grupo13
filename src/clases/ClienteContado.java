/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class ClienteContado extends Cliente {
    public static final double DESCUENTO = 0.05;

    public ClienteContado(String dni, String nombres, String apellidos, String estadoCivil, String dniConyuge,
                          String nombreConyuge, String telefono, String correo, double ingresoMensual) {
        super(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingresoMensual);
    }

    @Override public String getModalidad() { return "Contado"; }
    @Override public double aplicarCondicion(double precioUnidad) { return precioUnidad * (1 - DESCUENTO); }
    @Override public double getPorcentajeInicialMinimo() { return 0.30; }
    @Override public boolean financiaBanco() { return false; }
    @Override public String describirCondicion(double precioUnidad) {
        return String.format("Descuento por pago al contado (5%%): - S/ %,.2f", precioUnidad * DESCUENTO);
    }
}
