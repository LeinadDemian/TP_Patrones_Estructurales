package org.example.Proxy;

/**
 * Proxy que controla el acceso a archivos según permisos de usuario
 * Implementa el patrón Proxy para controlar el acceso a ArchivoReal
 */
public class ArchivoProxy {
    
    private ArchivoReal archivoReal;
    private Usuario usuario;
   private String nombreArchivo;
    
    public ArchivoProxy(String nombreArchivo, Usuario usuario) {
        this.nombreArchivo = nombreArchivo;
        this.usuario = usuario;
    }
    
    public void abrir() {
        if (usuario.tienePermisos()) {
            this.archivoReal = new ArchivoReal(nombreArchivo);
            System.out.println("Usuario " + usuario.getNombre() + " (" + usuario.getRol() + ") tiene permisos");
            archivoReal.abrir();
        } else {
            System.out.println("ACCESO DENEGADO: El usuario " + usuario.getNombre() + 
                             " (" + usuario.getRol() + ") no tiene permisos para abrir este archivo");
        }
    }
    
    public void leer() {
        if (usuario.tienePermisos()) {
            this.archivoReal = new ArchivoReal(nombreArchivo);
            archivoReal.leer();
        } else {
            System.out.println("ACCESO DENEGADO: El usuario " + usuario.getNombre() + 
                             " (" + usuario.getRol() + ") no tiene permisos para leer este archivo");
        }
    }
    
    public void cerrar() {
        if (usuario.tienePermisos()) {
            archivoReal.cerrar();
        } else {
            System.out.println("ACCESO DENEGADO: El usuario " + usuario.getNombre() + 
                             " (" + usuario.getRol() + ") no tiene permisos para cerrar este archivo");
        }
    }
}
