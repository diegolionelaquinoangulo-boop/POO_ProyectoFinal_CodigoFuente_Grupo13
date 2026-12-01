/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author Usuario
 */
public class Cuota {
    public static final String SEPARACION = "Separación";
    public static final String INICIAL = "Cuota inicial (firma)";
    public static final String DIRECTA = "Cuota directa";
    public static final String SALDO = "Saldo final";
    public static final double INTERES_MORATORIO_DIARIO = 0.0005; // 0.05% diario

    private int nro;
    private String tipo;
    private LocalDate vencimiento;
    private double monto;
    private boolean pagada;
    private LocalDate fechaPago;

    public Cuota(int nro, String tipo, LocalDate vencimiento, double monto) {
        this.nro = nro;
        this.tipo = tipo;
        this.vencimiento = vencimiento;
        this.monto = monto;
    }

    public int diasAtraso(LocalDate hoy) {
        if (pagada || !hoy.isAfter(vencimiento)) return 0;
        return (int) ChronoUnit.DAYS.between(vencimiento, hoy);
    }

    public boolean estaVencida(LocalDate hoy) { return diasAtraso(hoy) > 0; }

    public double mora(LocalDate hoy) { return monto * INTERES_MORATORIO_DIARIO * diasAtraso(hoy); }

    public int getNro() { return nro; }
    public String getTipo() { return tipo; }
    public LocalDate getVencimiento() { return vencimiento; }
    public void setVencimiento(LocalDate vencimiento) { this.vencimiento = vencimiento; }
    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
    public boolean isPagada() { return pagada; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void marcarPagada(LocalDate fecha) { this.pagada = true; this.fechaPago = fecha; }
}
