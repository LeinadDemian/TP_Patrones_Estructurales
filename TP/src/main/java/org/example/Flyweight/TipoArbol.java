package org.example.Flyweight;

/**
 * Clase que representa las propiedades intrínsecas de un árbol
 * Estas propiedades se comparten entre múltiples árboles del mismo tipo
 */
public class TipoArbol {
    
    private String tipo;
    private String textura;
    private String color;
    
    public TipoArbol(String tipo, String textura, String color) {
        this.tipo = tipo;
        this.textura = textura;
        this.color = color;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public String getTextura() {
        return textura;
    }
    
    public String getColor() {
        return color;
    }
    
    @Override
    public String toString() {
        return tipo + " (" + color + ", " + textura + ")";
    }
}
