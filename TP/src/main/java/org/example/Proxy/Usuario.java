package org.example.Proxy;

/**
 * Clase que representa un usuario del sistema
 */
public class Usuario {
    
    private String nombre;
    private String rol;
    
    public Usuario(String nombre, String rol) {
        this.nombre = nombre;
        this.rol = rol;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getRol() {
        return rol;
    }
    
    public boolean tienePermisos() {
        return "admin".equals(rol) || "editor".equals(rol);
    }
}
