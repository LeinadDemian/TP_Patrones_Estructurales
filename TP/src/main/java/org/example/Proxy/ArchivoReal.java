package org.example.Proxy;

/**
 * Clase que representa un archivo real
 * Esta es la clase que realmente abre y lee archivos
 */
public class ArchivoReal {
    
    private String nombreArchivo;
    
    public ArchivoReal(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
    
    public void abrir() {
        System.out.println("Abriendo archivo: " + nombreArchivo);
    }
    
    public void leer() {
        System.out.println("Leyendo contenido del archivo: " + nombreArchivo);
        System.out.println("Contenido: Este es el contenido del archivo " + nombreArchivo);
    }
    
    public void cerrar() {
        System.out.println("Cerrando archivo: " + nombreArchivo);
    }
}
