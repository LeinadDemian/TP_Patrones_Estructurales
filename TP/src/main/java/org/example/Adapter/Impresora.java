package org.example.Adapter;

/**
 * Interfaz común para todas las impresoras
 * Define el contrato y es la espareda por el sistema 
 */
public interface Impresora {
    void imprimir(String tipo, String contenido);
}

