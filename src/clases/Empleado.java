/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Empleado extends Usuario {
    private String dni;
    private String nombres;
    private String apellidos;
    private String cip;          // solo ingenieros
    private String codProyecto;  // proyecto a cargo (solo ingenieros)

    public Empleado(String dni, String nombres, String apellidos, String usuario, String clave,
                    String rol, String cip, String codProyecto) {
        super(usuario, clave, rol);
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.cip = cip;
        this.codProyecto = codProyecto;
    }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getCip() { return cip; }
    public void setCip(String cip) { this.cip = cip; }
    public String getCodProyecto() { return codProyecto; }
    public void setCodProyecto(String codProyecto) { this.codProyecto = codProyecto; }

    public String getNombreCompleto() { return nombres + " " + apellidos; }
}


