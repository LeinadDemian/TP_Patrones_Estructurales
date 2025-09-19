package org.example.Composite;

/**
 * Clase que representa un plato individual
 * Implementa ElementoMenu como hoja del patrón Composite
 */
public class Plato implements ElementoMenu {
    
    private String nombre;
    private double precio;
    
    public Plato(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public double getPrecio() {
        return precio;
    }
    
    @Override
    public void mostrar() {
        System.out.println("  - " + nombre + " - $" + precio);
    }
}
