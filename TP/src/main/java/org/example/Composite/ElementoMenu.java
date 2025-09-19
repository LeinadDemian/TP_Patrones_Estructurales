package org.example.Composite;

/**
 * Interfaz común para elementos del menú
 * Define el contrato que deben implementar tanto platos individuales como menús
 */
public interface ElementoMenu {
    String getNombre();
    double getPrecio();
    void mostrar();
}
