package org.example.Flyweight;

import java.util.HashMap;
import java.util.Map;

/**
 * Fábrica que implementa el patrón Flyweight
 * Reutiliza objetos TipoArbol para optimizar el uso de memoria
 */
public class FabricaDeArboles {
    
    private static Map<String, TipoArbol> tiposArbol = new HashMap<>();
    
    /**
     * Obtiene o crea un tipo de árbol
     */
    public static TipoArbol obtenerTipoArbol(String tipo, String textura, String color) {
        String clave = tipo + "_" + textura + "_" + color;
        
        if (!tiposArbol.containsKey(clave)) {
            tiposArbol.put(clave, new TipoArbol(tipo, textura, color));
            System.out.println("Creando nuevo tipo de árbol: " + clave);
        } else {
            System.out.println("Reutilizando tipo de árbol existente: " + clave);
        }
        
        return tiposArbol.get(clave);
    }
    
    /**
     * Obtiene la cantidad de tipos únicos creados
     */
    public static int getCantidadTiposUnicos() {
        return tiposArbol.size();
    }
}
