/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class ClienteMivivienda extends Cliente {
    public static final double VALOR_MAXIMO = 464200.0;
    public static final double BONO_BUEN_PAGADOR = 27400.0;

    public ClienteMivivienda(String dni, String nombres, String apellidos, String estadoCivil, String dniConyuge,
                             String nombreConyuge, String telefono, String correo, double ingresoMensual) {
        super(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingresoMensual);
    }

    @Override public String getModalidad() { return "Crédito Mivivienda"; }

    @Override
    public double aplicarCondicion(double precioUnidad) {
        return precioUnidad <= VALOR_MAXIMO ? precioUnidad - BONO_BUEN_PAGADOR : precioUnidad;
    }

    @Override public double getPorcentajeInicialMinimo() { return 0.075; }
    @Override public boolean financiaBanco() { return true; }

    @Override
    public String describirCondicion(double precioUnidad) {
        if (precioUnidad <= VALOR_MAXIMO)
            return String.format("Bono del Buen Pagador: - S/ %,.2f", BONO_BUEN_PAGADOR);
        return String.format("La unidad supera el valor máximo Mivivienda (S/ %,.2f): no aplica el Bono del Buen Pagador", VALOR_MAXIMO);
    }
}

