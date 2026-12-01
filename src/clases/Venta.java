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
public class Venta {
    public static final String SEPARADA = "Separada";
    public static final String FIRMADA = "Contrato Firmado";
    public static final String MOROSIDAD = "En Morosidad";
    public static final String ENTREGADA = "Entregada";
    public static final String DESISTIDA = "Desistida";

    /** Monto fijo de separacion (se descuenta de la cuota inicial). */
    public static final double MONTO_SEPARACION = 2000.0;
    public static final int DIAS_SEPARACION = 15;
    /** 50% del precio es terreno (no gravado); el IGV 18% se aplica solo al otro 50%. */
    public static final double TASA_IGV_EFECTIVA = 0.5 * 0.18;

    private int nroContrato;
    private String dniCliente;
    private String codProyecto;
    private String codUnidad;
    private String asesor;
    private String copropietarios;
    private String[] adCodigos;
    private int[] adCantidades;
    private String codPaquete;
    private double montoInicial;
    private int nCuotas;
    private String estado;
    private LocalDate fechaRegistro;

    private double precioUnidadLista;   // segun tipo de unidad
    private double precioUnidadNeto;    // con descuento / bono
    private double montoAdicionales;
    private double montoPaquete;

    private Cuota[] cronograma = new Cuota[0];
    private String[] historial = new String[10];
    private int totalHistorial = 0;

    public Venta(int nroContrato, String dniCliente, String codProyecto, String codUnidad, String asesor,
                 String copropietarios, String[] adCodigos, int[] adCantidades, String codPaquete,
                 double montoInicial, int nCuotas, LocalDate fechaRegistro) {
        this.nroContrato = nroContrato;
        this.dniCliente = dniCliente;
        this.codProyecto = codProyecto;
        this.codUnidad = codUnidad;
        this.asesor = asesor;
        this.copropietarios = copropietarios;
        this.adCodigos = adCodigos;
        this.adCantidades = adCantidades;
        this.codPaquete = codPaquete;
        this.montoInicial = montoInicial;
        this.nCuotas = nCuotas;
        this.fechaRegistro = fechaRegistro;
        this.estado = SEPARADA;
    }

    public void registrarHistorial(LocalDate fecha, String texto) {
        if (totalHistorial == historial.length) {
            String[] n = new String[historial.length * 2];
            for (int i = 0; i < totalHistorial; i++) n[i] = historial[i];
            historial = n;
        }
        historial[totalHistorial++] = utilitario.Fechas.formatear(fecha) + " - " + texto;
    }

    public String[] getHistorial() {
        String[] r = new String[totalHistorial];
        for (int i = 0; i < totalHistorial; i++) r[i] = historial[i];
        return r;
    }

    public double getPrecioVenta() { return precioUnidadNeto + montoAdicionales + montoPaquete; }
    public double getIgvTotal() { return getPrecioVenta() * TASA_IGV_EFECTIVA; }
    public double getPrecioTotal() { return getPrecioVenta() + getIgvTotal(); }

    public boolean estaCerrada() { return estado.equals(ENTREGADA) || estado.equals(DESISTIDA); }

    public int getNroContrato() { return nroContrato; }
    public String getDniCliente() { return dniCliente; }
    public String getCodProyecto() { return codProyecto; }
    public String getCodUnidad() { return codUnidad; }
    public String getAsesor() { return asesor; }
    public String getCopropietarios() { return copropietarios; }
    public String[] getAdCodigos() { return adCodigos; }
    public int[] getAdCantidades() { return adCantidades; }
    public String getCodPaquete() { return codPaquete; }
    public double getMontoInicial() { return montoInicial; }
    public int getNCuotas() { return nCuotas; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public double getPrecioUnidadLista() { return precioUnidadLista; }
    public void setPrecioUnidadLista(double v) { this.precioUnidadLista = v; }
    public double getPrecioUnidadNeto() { return precioUnidadNeto; }
    public void setPrecioUnidadNeto(double v) { this.precioUnidadNeto = v; }
    public double getMontoAdicionales() { return montoAdicionales; }
    public void setMontoAdicionales(double v) { this.montoAdicionales = v; }
    public double getMontoPaquete() { return montoPaquete; }
    public void setMontoPaquete(double v) { this.montoPaquete = v; }
    public Cuota[] getCronograma() { return cronograma; }
    public void setCronograma(Cuota[] cronograma) { this.cronograma = cronograma; }

    @Override
    public String toString() { return "Contrato N° " + nroContrato + " - Unidad " + codUnidad + " (" + estado + ")"; }
}
