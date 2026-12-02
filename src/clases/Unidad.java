/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Unidad {
    public static final String DISPONIBLE = "Disponible";
    public static final String SEPARADA = "Separada";
    public static final String VENDIDA = "Vendida";
    public static final String ENTREGADA = "Entregada";
    public static final String[] ESTADOS = {DISPONIBLE, SEPARADA, VENDIDA, ENTREGADA};
    public static final String[] VISTAS = {"Exterior", "Interior"};
    public static final String[] TIPOS = {"Flat", "Dúplex", "Penthouse"};

    protected String codigo;
    protected String codProyecto;
    protected String torre;
    protected int piso;
    protected double areaTechada;
    protected double areaLibre;
    protected int dormitorios;
    protected String vista;
    protected double precioM2;
    protected String estado;

    public Unidad(String codigo, String codProyecto, String torre, int piso, double areaTechada,
                  double areaLibre, int dormitorios, String vista, double precioM2, String estado) {
        this.codigo = codigo;
        this.codProyecto = codProyecto;
        this.torre = torre;
        this.piso = piso;
        this.areaTechada = areaTechada;
        this.areaLibre = areaLibre;
        this.dormitorios = dormitorios;
        this.vista = vista;
        this.precioM2 = precioM2;
        this.estado = estado;
    }

    /** Precio base: area techada por precio por m2. */
    public double calcularPrecio() { return areaTechada * precioM2; }

    public String getTipo() { return "Unidad"; }

    /** Fabrica: crea la subclase correspondiente al tipo elegido. */
    public static Unidad crear(String tipo, String codigo, String codProyecto, String torre, int piso,
                               double techada, double libre, int dorm, String vista, double m2, String estado) {
        if (tipo.equals("Flat")) return new Flat(codigo, codProyecto, torre, piso, techada, libre, dorm, vista, m2, estado);
        if (tipo.equals("Dúplex")) return new Duplex(codigo, codProyecto, torre, piso, techada, libre, dorm, vista, m2, estado);
        return new Penthouse(codigo, codProyecto, torre, piso, techada, libre, dorm, vista, m2, estado);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getCodProyecto() { return codProyecto; }
    public String getTorre() { return torre; }
    public void setTorre(String torre) { this.torre = torre; }
    public int getPiso() { return piso; }
    public void setPiso(int piso) { this.piso = piso; }
    public double getAreaTechada() { return areaTechada; }
    public void setAreaTechada(double areaTechada) { this.areaTechada = areaTechada; }
    public double getAreaLibre() { return areaLibre; }
    public void setAreaLibre(double areaLibre) { this.areaLibre = areaLibre; }
    public int getDormitorios() { return dormitorios; }
    public void setDormitorios(int dormitorios) { this.dormitorios = dormitorios; }
    public String getVista() { return vista; }
    public void setVista(String vista) { this.vista = vista; }
    public double getPrecioM2() { return precioM2; }
    public void setPrecioM2(double precioM2) { this.precioM2 = precioM2; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    
    @Override
    public String toString() { return "Torre " + torre + " - " + codigo + " (" + estado + ")"; }
}
