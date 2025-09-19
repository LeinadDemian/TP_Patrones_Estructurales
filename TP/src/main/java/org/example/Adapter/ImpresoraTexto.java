package org.example.Adapter;

/**
 * Clase incompatible con el sistema existente
 * Tiene una interfaz diferente que necesita ser adaptada
 */
class ImpresoraTexto {
    void imprimirTextoPlano(String contenido) {
        System.out.println("Imprimiendo en texto plano: " + contenido);
    }
}