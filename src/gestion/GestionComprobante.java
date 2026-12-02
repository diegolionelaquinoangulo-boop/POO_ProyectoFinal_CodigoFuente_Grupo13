/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Comprobante;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionComprobante {
    private Comprobante[] comprobantes = new Comprobante[20];
    private int total = 0;
    private int correlativoBoleta = 0;
    private int correlativoFactura = 0;

    public String siguienteNumero(String tipo) {
        if (tipo.equals(Comprobante.FACTURA)) return String.format("F001-%08d", ++correlativoFactura);
        return String.format("B001-%08d", ++correlativoBoleta);
    }

    public void registrar(Comprobante c) {
        if (total == comprobantes.length) comprobantes = Arrays.copyOf(comprobantes, total * 2);
        comprobantes[total++] = c;
    }

    public Comprobante[] obtenerComprobantes() { return Arrays.copyOf(comprobantes, total); }

    public Comprobante[] porVenta(int nroContrato) {
        Comprobante[] r = new Comprobante[total];
        int n = 0;
        for (int i = 0; i < total; i++) if (comprobantes[i].getNroContrato() == nroContrato) r[n++] = comprobantes[i];
        return Arrays.copyOf(r, n);
    }

    public int obtenerTotal() { return total; }
}

