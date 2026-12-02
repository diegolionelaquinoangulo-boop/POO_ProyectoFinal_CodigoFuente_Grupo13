/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class ClienteHipotecario extends Cliente {
    public ClienteHipotecario(String dni, String nombres, String apellidos, String estadoCivil, String dniConyuge,
                              String nombreConyuge, String telefono, String correo, double ingresoMensual) {
        super(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingresoMensual);
    }

    @Override public String getModalidad() { return "Crédito Hipotecario"; }
    @Override public double getPorcentajeInicialMinimo() { return 0.10; }
    @Override public boolean financiaBanco() { return true; }
    @Override public String describirCondicion(double precioUnidad) {
        return "Crédito Hipotecario: cuota inicial mínima 10%; el saldo lo desembolsa el banco";
    }
}

