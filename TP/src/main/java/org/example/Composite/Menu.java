package org.example.Composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un menú completo
 * Implementa ElementoMenu como compuesto del patrón Composite
 * Puede contener tanto platos individuales como otros menús
 */
public class Menu implements ElementoMenu {
    
    private String nombre;
    private List<ElementoMenu> elementos;
    
    public Menu(String nombre) {
        this.nombre = nombre;
        this.elementos = new ArrayList<>();
    }
    
    public void agregarElemento(ElementoMenu elemento) {
        elementos.add(elemento);
    }
    
    public void removerElemento(ElementoMenu elemento) {
        elementos.remove(elemento);
    }
    
    @Override
    public String getNombre() {
        return nombre;
    }
    
    @Override
    public double getPrecio() {
        double precioTotal = 0;
        for (ElementoMenu elemento : elementos) {
            precioTotal += elemento.getPrecio();
        }
        return precioTotal;
    }
    
    @Override
    public void mostrar() {
        System.out.println("\nombre");
        System.out.println("Precio total: $" + getPrecio());
        System.out.println("Elementos incluidos:");
        
        for (ElementoMenu elemento : elementos) {
            elemento.mostrar();
        }
        
    }
}
