package org.example.Facade;

/**
 * Clase que gestiona los productos en el carrito
 */
public class Carrito {
    
    public void agregarProducto(String producto) {
        System.out.println("Agregando producto al carrito: " + producto);
    }
    
    public void calcularTotal() {
        System.out.println("Calculando total del carrito...");
    }
    
    public void vaciarCarrito() {
        System.out.println("Vaciando carrito...");
    }
}
