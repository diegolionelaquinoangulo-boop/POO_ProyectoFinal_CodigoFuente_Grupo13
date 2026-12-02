/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestion;

import clases.Adicional;
import clases.AvanceObra;
import clases.Cliente;
import clases.Comprobante;
import clases.Cuota;
import clases.Paquete;
import clases.Proyecto;
import clases.Unidad;
import clases.Venta;
import java.time.LocalDate;
import java.util.Arrays;

/**
 *
 * @author Usuario
 */
public class GestionVenta {
    public static final double MAX_CUOTA_SOBRE_INGRESO = 0.30;
    public static final int MOROSIDAD_CUOTAS = 3;

    private final Sistema sis;
    private Venta[] ventas = new Venta[20];
    private int total = 0;
    private int correlativo = 1;

    public GestionVenta(Sistema sis) { this.sis = sis; }

    public Venta[] obtenerVentas() { return Arrays.copyOf(ventas, total); }
    public int obtenerTotal() { return total; }

    public Venta buscar(int nroContrato) {
        for (int i = 0; i < total; i++) if (ventas[i].getNroContrato() == nroContrato) return ventas[i];
        return null;
    }

    public boolean tieneVentasCliente(String dni) {
        for (int i = 0; i < total; i++) if (ventas[i].getDniCliente().equals(dni)) return true;
        return false;
    }

    public boolean tieneVentasProyecto(String codProyecto) {
        for (int i = 0; i < total; i++) if (ventas[i].getCodProyecto().equals(codProyecto)) return true;
        return false;
    }

    public boolean tieneVentasUnidad(String codProyecto, String codUnidad) {
        for (int i = 0; i < total; i++)
            if (ventas[i].getCodProyecto().equals(codProyecto) && ventas[i].getCodUnidad().equals(codUnidad)) return true;
        return false;
    }

    public boolean tieneVentasAdicional(String codProyecto, String codAdicional) {
        for (int i = 0; i < total; i++) {
            Venta v = ventas[i];
            if (!v.getCodProyecto().equals(codProyecto)) continue;
            for (String c : v.getAdCodigos()) if (c.equals(codAdicional)) return true;
        }
        return false;
    }

    public boolean tieneVentasPaquete(String codProyecto, String codPaquete) {
        for (int i = 0; i < total; i++)
            if (ventas[i].getCodProyecto().equals(codProyecto) && ventas[i].getCodPaquete().equals(codPaquete)) return true;
        return false;
    }

    public double[] calcularMontos(Cliente c, Unidad u, String[] adCod, int[] adCant, Paquete paq) {
        double lista = u.calcularPrecio();           // polimorfismo: Flat / Duplex / Penthouse
        double neto = c.aplicarCondicion(lista);     // polimorfismo: Contado / Hipotecario / Mivivienda
        double adic = 0;
        for (int i = 0; i < adCod.length; i++) {
            Adicional a = sis.adicionales.buscar(u.getCodProyecto(), adCod[i]);
            if (a != null) adic += a.getPrecio() * adCant[i];
        }
        double pq = paq == null ? 0 : paq.getPrecioPromo();   // el precio promocional no se recalcula
        return new double[]{lista, neto, adic, pq};
    }

    public static double cuotaMensualConIgv(double inicial, int nCuotas) {
        return ((inicial - Venta.MONTO_SEPARACION) / nCuotas) * (1 + Venta.TASA_IGV_EFECTIVA);
    }

    public String validarComprobante(String tipo, String ruc, String razon) {
        if (tipo.equals(Comprobante.FACTURA)) {
            if (!ruc.matches("\\d{11}")) return "Para emitir Factura se requiere un RUC de 11 dígitos.";
            if (razon.trim().isEmpty()) return "Para emitir Factura se requiere la razón social.";
        }
        return null;
    }

    public String validar(Cliente c, Unidad u, String[] adCod, int[] adCant, Paquete paq,
                          double inicial, int nCuotas, String tipoComp, String ruc, String razon) {
        if (c == null) return "Seleccione un cliente.";
        if (u == null) return "Seleccione una unidad inmobiliaria.";
        if (!u.getEstado().equals(Unidad.DISPONIBLE)) {
            String causa = u.getEstado().equals(Unidad.SEPARADA) ? "ya fue separado por otro cliente"
                    : u.getEstado().equals(Unidad.VENDIDA) ? "ya fue vendido a otro cliente" : "ya fue entregado";
            return "El departamento " + u.getCodigo() + " de la Torre " + u.getTorre() + " " + causa + ".";
        }
        if (nCuotas < 1 || nCuotas > 24) return "El número de cuotas directas debe estar entre 1 y 24.";
        double[] m = calcularMontos(c, u, adCod, adCant, paq);
        double precioVenta = m[1] + m[2] + m[3];
        double min = precioVenta * c.getPorcentajeInicialMinimo();
        if (inicial < min)
            return String.format("La cuota inicial (S/ %,.2f) no cumple el mínimo para la modalidad %s: %.1f%% del precio de venta = S/ %,.2f.",
                    inicial, c.getModalidad(), c.getPorcentajeInicialMinimo() * 100, min);
        if (inicial <= Venta.MONTO_SEPARACION)
            return String.format("La cuota inicial debe ser mayor al monto de separación (S/ %,.2f).", Venta.MONTO_SEPARACION);
        if (inicial > precioVenta)
            return String.format("La cuota inicial no puede superar el precio de venta (S/ %,.2f).", precioVenta);
        double cuota = cuotaMensualConIgv(inicial, nCuotas);
        double tope = c.getIngresoMensual() * MAX_CUOTA_SOBRE_INGRESO;
        if (cuota > tope)
            return String.format("La cuota mensual (S/ %,.2f) supera el 30%% del ingreso mensual familiar del cliente (S/ %,.2f).", cuota, tope);
        Adicional[] delProyecto = sis.adicionales.porProyecto(u.getCodProyecto());
        for (Adicional a : delProyecto) {
            int req = 0;
            for (int i = 0; i < adCod.length; i++) if (adCod[i].equals(a.getCodigo())) req += adCant[i];
            if (paq != null) req += paq.cantidadDe(a.getCodigo());
            if (req > a.getCantidad())
                return "No hay suficiente disponibilidad de \"" + a.getNombre() + "\" en el proyecto " + u.getCodProyecto()
                        + " (solicitado: " + req + ", disponible: " + a.getCantidad() + ").";
        }
        return validarComprobante(tipoComp, ruc, razon);
    }

    public Venta registrar(Cliente c, Unidad u, String asesor, String copropietarios, String[] adCod, int[] adCant,
                           Paquete paq, double inicial, int nCuotas, String tipoComp, String ruc, String razon) {
        LocalDate hoy = sis.getHoy();
        double[] m = calcularMontos(c, u, adCod, adCant, paq);
        Venta v = new Venta(correlativo++, c.getDni(), u.getCodProyecto(), u.getCodigo(), asesor, copropietarios,
                adCod, adCant, paq == null ? "" : paq.getCodigo(), inicial, nCuotas, hoy);
        v.setPrecioUnidadLista(m[0]);
        v.setPrecioUnidadNeto(m[1]);
        v.setMontoAdicionales(m[2]);
        v.setMontoPaquete(m[3]);
        v.setCronograma(generarCronograma(v));
        consumirStock(v, -1);
        u.setEstado(Unidad.SEPARADA);
        if (total == ventas.length) ventas = Arrays.copyOf(ventas, total * 2);
        ventas[total++] = v;

        v.registrarHistorial(hoy, "Venta registrada por " + asesor + ". Unidad separada hasta el "
                + utilitario.Fechas.formatear(hoy.plusDays(Venta.DIAS_SEPARACION)));
        Cuota sep = v.getCronograma()[0];
        Comprobante comp = emitirComprobante(v, sep, tipoComp, ruc, razon);
        sep.marcarPagada(hoy);
        v.registrarHistorial(hoy, String.format("Pago de separación S/ %,.2f (%s %s)", sep.getMonto() * (1 + Venta.TASA_IGV_EFECTIVA),
                comp.getTipo(), comp.getNumero()));
        return v;
    }

    private Cuota[] generarCronograma(Venta v) {
        double resto = v.getMontoInicial() - Venta.MONTO_SEPARACION;
        int n = v.getNCuotas();
        double saldo = v.getPrecioVenta() - v.getMontoInicial();
        boolean haySaldo = saldo > 0.005;
        Cuota[] cr = new Cuota[1 + n + (haySaldo ? 1 : 0)];
        LocalDate f0 = v.getFechaRegistro();
        cr[0] = new Cuota(0, Cuota.SEPARACION, f0, Venta.MONTO_SEPARACION);
        double base = Math.round(resto / n * 100.0) / 100.0;
        LocalDate ultima = f0;
        for (int i = 1; i <= n; i++) {
            double monto = (i == n) ? Math.round((resto - base * (n - 1)) * 100.0) / 100.0 : base;
            ultima = f0.plusDays(Venta.DIAS_SEPARACION + 30L * (i - 1));
            cr[i] = new Cuota(i, i == 1 ? Cuota.INICIAL : Cuota.DIRECTA, ultima, monto);
        }
        if (haySaldo) {
            Proyecto p = sis.proyectos.buscar(v.getCodProyecto());
            LocalDate venc = ultima.plusDays(30);
            if (p != null && p.getFechaEntrega().isAfter(venc)) venc = p.getFechaEntrega();
            cr[n + 1] = new Cuota(n + 1, Cuota.SALDO, venc, Math.round(saldo * 100.0) / 100.0);
        }
        return cr;
    }

    private void consumirStock(Venta v, int sentido) {
        Adicional[] lista = sis.adicionales.porProyecto(v.getCodProyecto());
        Paquete paq = v.getCodPaquete().isEmpty() ? null : sis.paquetes.buscar(v.getCodProyecto(), v.getCodPaquete());
        for (Adicional a : lista) {
            int n = 0;
            for (int i = 0; i < v.getAdCodigos().length; i++) if (v.getAdCodigos()[i].equals(a.getCodigo())) n += v.getAdCantidades()[i];
            if (paq != null) n += paq.cantidadDe(a.getCodigo());
            a.setCantidad(a.getCantidad() + sentido * n);
        }
    }

    public double[] importesCuota(Cuota c) {
        double neto = c.getMonto();
        double igv = neto * Venta.TASA_IGV_EFECTIVA;
        double mora = c.mora(sis.getHoy());
        return new double[]{neto, igv, mora, neto + igv + mora};
    }

    private Comprobante emitirComprobante(Venta v, Cuota c, String tipo, String ruc, String razon) {
        double[] imp = importesCuota(c);
        double pv = v.getPrecioVenta();
        String concepto = c.getTipo() + (c.getNro() > 0 ? " N° " + c.getNro() : "") + " - Contrato " + v.getNroContrato();
        Comprobante comp = new Comprobante(sis.comprobantes.siguienteNumero(tipo), tipo, ruc, razon, v.getNroContrato(),
                v.getDniCliente(), v.getCodProyecto(), concepto, sis.getHoy(),
                imp[0] * v.getPrecioUnidadNeto() / pv, imp[0] * v.getMontoAdicionales() / pv, imp[0] * v.getMontoPaquete() / pv,
                imp[2], imp[1]);
        sis.comprobantes.registrar(comp);
        return comp;
    }

    public String validarCobro(Venta v, int idx, boolean desembolso, String tipo, String ruc, String razon) {
        actualizarVencimientos();
        if (v.estaCerrada())
            return "La venta N° " + v.getNroContrato() + " está \"" + v.getEstado() + "\" y no puede modificarse.";
        Cuota c = v.getCronograma()[idx];
        if (c.isPagada()) return "Esa cuota ya fue pagada.";
        Cliente cli = sis.clientes.buscar(v.getDniCliente());
        boolean esSaldo = c.getTipo().equals(Cuota.SALDO);
        boolean banco = cli != null && cli.financiaBanco();
        if (desembolso && !(esSaldo && banco))
            return "El desembolso del banco solo aplica al saldo final de una venta con crédito hipotecario o Mivivienda.";
        if (!desembolso && esSaldo && banco)
            return "El saldo final de esta venta lo desembolsa el banco: use \"Registrar desembolso del banco\".";
        for (int j = 0; j < idx; j++)
            if (!v.getCronograma()[j].isPagada()) return "Debe pagar primero la cuota N° " + v.getCronograma()[j].getNro()
                    + " (" + v.getCronograma()[j].getTipo() + ").";
        return validarComprobante(tipo, ruc, razon);
    }

    public Comprobante cobrar(Venta v, int idx, boolean desembolso, String tipo, String ruc, String razon) {
        LocalDate hoy = sis.getHoy();
        Cuota c = v.getCronograma()[idx];
        Comprobante comp = emitirComprobante(v, c, tipo, ruc, razon);
        c.marcarPagada(hoy);
        String detalle = String.format(" S/ %,.2f (%s %s)", comp.getTotal(), comp.getTipo(), comp.getNumero());
        if (desembolso) {
            v.registrarHistorial(hoy, "Desembolso del banco:" + detalle);
        } else if (c.getTipo().equals(Cuota.INICIAL) && v.getEstado().equals(Venta.SEPARADA)) {
            v.setEstado(Venta.FIRMADA);
            Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
            if (u != null) u.setEstado(Unidad.VENDIDA);
            v.registrarHistorial(hoy, "Firma de contrato: pago de la cuota inicial." + detalle + " Venta -> Contrato Firmado, unidad -> Vendida");
        } else {
            v.registrarHistorial(hoy, "Pago de " + c.getTipo() + (c.getNro() > 0 ? " N° " + c.getNro() : "") + ":" + detalle);
        }
        evaluarMorosidad(v);
        return comp;
    }

    public void actualizarVencimientos() {
        LocalDate hoy = sis.getHoy();
        for (int i = 0; i < total; i++) {
            Venta v = ventas[i];
            if (v.getEstado().equals(Venta.SEPARADA) && hoy.isAfter(v.getFechaRegistro().plusDays(Venta.DIAS_SEPARACION))) {
                v.setEstado(Venta.DESISTIDA);
                Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
                if (u != null) u.setEstado(Unidad.DISPONIBLE);
                consumirStock(v, +1);
                v.registrarHistorial(hoy, "Separación vencida sin firma de contrato. Venta -> Desistida, unidad -> Disponible");
            } else {
                evaluarMorosidad(v);
            }
        }
    }

    private void evaluarMorosidad(Venta v) {
        LocalDate hoy = sis.getHoy();
        if (v.getEstado().equals(Venta.FIRMADA) && cuotasVencidas(v) >= MOROSIDAD_CUOTAS) {
            v.setEstado(Venta.MOROSIDAD);
            v.registrarHistorial(hoy, "Tres o más cuotas vencidas. Venta -> En Morosidad");
        } else if (v.getEstado().equals(Venta.MOROSIDAD) && cuotasVencidas(v) < MOROSIDAD_CUOTAS) {
            v.setEstado(Venta.FIRMADA);
            v.registrarHistorial(hoy, "Cuotas regularizadas. Venta -> Contrato Firmado");
        }
    }

    public int cuotasVencidas(Venta v) {
        int n = 0;
        for (Cuota c : v.getCronograma())
            if (!c.getTipo().equals(Cuota.SALDO) && c.estaVencida(sis.getHoy())) n++;
        return n;
    }

    public double montoVencido(Venta v) {
        double t = 0;
        for (Cuota c : v.getCronograma())
            if (c.estaVencida(sis.getHoy())) t += c.getMonto() * (1 + Venta.TASA_IGV_EFECTIVA);
        return t;
    }

    public double moraVigente(Venta v) {
        double t = 0;
        for (Cuota c : v.getCronograma()) t += c.mora(sis.getHoy());
        return t;
    }

    public int maxDiasAtraso(Venta v) {
        int m = 0;
        for (Cuota c : v.getCronograma()) m = Math.max(m, c.diasAtraso(sis.getHoy()));
        return m;
    }

    public double saldoPendiente(Venta v) {
        double t = 0;
        for (Cuota c : v.getCronograma()) if (!c.isPagada()) t += c.getMonto() * (1 + Venta.TASA_IGV_EFECTIVA);
        return t;
    }

    public double totalPagado(Venta v) {
        double t = 0;
        for (Cuota c : v.getCronograma()) if (c.isPagada()) t += c.getMonto() * (1 + Venta.TASA_IGV_EFECTIVA);
        return t;
    }

    public String estadoCuenta(Venta v) {
        Cliente cli = sis.clientes.buscar(v.getDniCliente());
        Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
        StringBuilder sb = new StringBuilder();
        sb.append("ESTADO DE CUENTA - CONTRATO N° ").append(v.getNroContrato()).append("\n");
        sb.append("Fecha de emisión: ").append(utilitario.Fechas.formatear(sis.getHoy())).append("\n\n");
        sb.append("Cliente: ").append(cli == null ? v.getDniCliente() : cli.toString()).append("\n");
        if (cli != null) sb.append("Modalidad: ").append(cli.getModalidad()).append("\n");
        if (!v.getCopropietarios().isEmpty()) sb.append("Copropietarios: ").append(v.getCopropietarios()).append("\n");
        sb.append("Proyecto: ").append(v.getCodProyecto()).append("   Unidad: ").append(v.getCodUnidad());
        if (u != null) sb.append(" (").append(u.getTipo()).append(", Torre ").append(u.getTorre()).append(", piso ").append(u.getPiso()).append(")");
        sb.append("\nEstado de la venta: ").append(v.getEstado()).append("\n\n");
        sb.append(String.format("Precio de la unidad (lista)        : %,15.2f%n", v.getPrecioUnidadLista()));
        sb.append(String.format("Precio de la unidad (con cond.)    : %,15.2f%n", v.getPrecioUnidadNeto()));
        sb.append(String.format("Adicionales                        : %,15.2f%n", v.getMontoAdicionales()));
        sb.append(String.format("Paquete promocional                : %,15.2f%n", v.getMontoPaquete()));
        sb.append(String.format("Precio de venta (sin IGV)          : %,15.2f%n", v.getPrecioVenta()));
        sb.append(String.format("IGV (18%% sobre el 50%% construcción): %,15.2f%n", v.getIgvTotal()));
        sb.append(String.format("PRECIO TOTAL                       : %,15.2f%n%n", v.getPrecioTotal()));
        sb.append(String.format("Pagado (incluye IGV)               : %,15.2f%n", totalPagado(v)));
        sb.append(String.format("Cuotas vencidas                    : %d  (monto S/ %,.2f, mora S/ %,.2f)%n",
                cuotasVencidas(v), montoVencido(v), moraVigente(v)));
        sb.append(String.format("SALDO PENDIENTE                    : %,15.2f%n", saldoPendiente(v)));
        return sb.toString();
    }

    
    public String validarEntrega(Venta v) {
        if (v.getEstado().equals(Venta.ENTREGADA)) return "La unidad ya fue entregada.";
        if (v.getEstado().equals(Venta.DESISTIDA)) return "La venta fue desistida; no se puede entregar.";
        if (v.getEstado().equals(Venta.SEPARADA)) return "El contrato aún no ha sido firmado.";
        if (v.getEstado().equals(Venta.MOROSIDAD)) return "La venta se encuentra en morosidad.";
        double saldo = saldoPendiente(v);
        if (saldo > 0.01) return String.format("La venta aún tiene un saldo pendiente de S/ %,.2f.", saldo);
        Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
        if (u == null) return "No se encontró la unidad de la venta.";
        double av = sis.avances.ponderadoTorre(v.getCodProyecto(), u.getTorre());
        if (av < 99.999)
            return String.format("La Torre %s tiene un avance de obra de %.1f%%; se requiere 100%% para entregar.", u.getTorre(), av);
        return null;
    }

    public void entregar(Venta v) {
        Unidad u = sis.unidades.buscar(v.getCodProyecto(), v.getCodUnidad());
        u.setEstado(Unidad.ENTREGADA);
        v.setEstado(Venta.ENTREGADA);
        v.registrarHistorial(sis.getHoy(), "Entrega de la unidad. Venta -> Entregada, unidad -> Entregada");
    }
}
