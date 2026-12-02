/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Cliente {
    public static final String[] ESTADOS_CIVILES = {"Soltero", "Casado", "Conviviente", "Divorciado", "Viudo"};
    public static final String[] MODALIDADES = {"Contado", "Crédito Hipotecario", "Crédito Mivivienda"};

    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String estadoCivil;
    protected String dniConyuge;
    protected String nombreConyuge;
    protected String telefono;
    protected String correo;
    protected double ingresoMensual;

    public Cliente(String dni, String nombres, String apellidos, String estadoCivil, String dniConyuge,
                   String nombreConyuge, String telefono, String correo, double ingresoMensual) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.dniConyuge = dniConyuge;
        this.nombreConyuge = nombreConyuge;
        this.telefono = telefono;
        this.correo = correo;
        this.ingresoMensual = ingresoMensual;
    }

    public String getModalidad() { return "Cliente"; }

    /** Precio de la unidad luego de aplicar el descuento o bono de la modalidad. */
    public double aplicarCondicion(double precioUnidad) { return precioUnidad; }

    /** Porcentaje minimo de cuota inicial sobre el precio de venta. */
    public double getPorcentajeInicialMinimo() { return 0.30; }

    /** true si el saldo restante lo desembolsa un banco. */
    public boolean financiaBanco() { return false; }

    /** Texto informativo de la condicion aplicada (para el resumen de la venta). */
    public String describirCondicion(double precioUnidad) { return "Sin condiciones especiales"; }

    public static Cliente crear(String modalidad, String dni, String nombres, String apellidos, String estadoCivil,
                                String dniConyuge, String nombreConyuge, String telefono, String correo, double ingreso) {
        if (modalidad.equals("Contado"))
            return new ClienteContado(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingreso);
        if (modalidad.equals("Crédito Hipotecario"))
            return new ClienteHipotecario(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingreso);
        return new ClienteMivivienda(dni, nombres, apellidos, estadoCivil, dniConyuge, nombreConyuge, telefono, correo, ingreso);
    }

    public String getDni() { return dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getEstadoCivil() { return estadoCivil; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    public String getDniConyuge() { return dniConyuge; }
    public void setDniConyuge(String dniConyuge) { this.dniConyuge = dniConyuge; }
    public String getNombreConyuge() { return nombreConyuge; }
    public void setNombreConyuge(String nombreConyuge) { this.nombreConyuge = nombreConyuge; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public double getIngresoMensual() { return ingresoMensual; }
    public void setIngresoMensual(double ingresoMensual) { this.ingresoMensual = ingresoMensual; }
    public String getNombreCompleto() { return nombres + " " + apellidos; }

    @Override
    public String toString() { return dni + " - " + getNombreCompleto(); }
}

