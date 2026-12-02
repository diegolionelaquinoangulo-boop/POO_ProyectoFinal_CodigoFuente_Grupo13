/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.time.LocalDate;

/**
 *
 * @author Usuario
 */
public class Comprobante {
    public static final String BOLETA = "Boleta";
    public static final String FACTURA = "Factura";

    private String numero;
    private String tipo;
    private String ruc;
    private String razonSocial;
    private int nroContrato;
    private String dniCliente;
    private String codProyecto;
    private String concepto;
    private LocalDate fecha;
    private double montoUnidad;
    private double montoAdicionales;
    private double montoPaquete;
    private double mora;
    private double igv;

    public Comprobante(String numero, String tipo, String ruc, String razonSocial, int nroContrato, String dniCliente,
                       String codProyecto, String concepto, LocalDate fecha, double montoUnidad,
                       double montoAdicionales, double montoPaquete, double mora, double igv) {
        this.numero = numero;
        this.tipo = tipo;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.nroContrato = nroContrato;
        this.dniCliente = dniCliente;
        this.codProyecto = codProyecto;
        this.concepto = concepto;
        this.fecha = fecha;
        this.montoUnidad = montoUnidad;
        this.montoAdicionales = montoAdicionales;
        this.montoPaquete = montoPaquete;
        this.mora = mora;
        this.igv = igv;
    }

    public double getSubtotal() { return montoUnidad + montoAdicionales + montoPaquete; }
    public double getTotal() { return getSubtotal() + igv + mora; }

    public String getNumero() { return numero; }
    public String getTipo() { return tipo; }
    public String getRuc() { return ruc; }
    public String getRazonSocial() { return razonSocial; }
    public int getNroContrato() { return nroContrato; }
    public String getDniCliente() { return dniCliente; }
    public String getCodProyecto() { return codProyecto; }
    public String getConcepto() { return concepto; }
    public LocalDate getFecha() { return fecha; }
    public double getMontoUnidad() { return montoUnidad; }
    public double getMontoAdicionales() { return montoAdicionales; }
    public double getMontoPaquete() { return montoPaquete; }
    public double getMora() { return mora; }
    public double getIgv() { return igv; }
}

