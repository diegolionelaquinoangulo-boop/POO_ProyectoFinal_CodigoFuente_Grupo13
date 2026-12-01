/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author Usuario
 */
public class Usuario {
    public static final String ADMIN = "Administrador";
    public static final String ASESOR = "Asesor Inmobiliario";
    public static final String INGENIERO = "Ingeniero Residente";
    public static final String[] ROLES = {ADMIN, ASESOR, INGENIERO};

    private String usuario;
    private String clave;
    private String rol;

    public Usuario(String usuario, String clave, String rol) {
        this.usuario = usuario;
        this.clave = clave;
        this.rol = rol;
    }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
