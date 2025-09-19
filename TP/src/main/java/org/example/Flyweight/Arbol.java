package org.example.Flyweight;

/**
 * Clase que representa un árbol individual
 * Contiene propiedades extrínsecas (posición) y referencia a propiedades intrínsecas
 */
public class Arbol {
    
    private int x;
    private int y;
    private TipoArbol tipoArbol;
    
    public Arbol(int x, int y, TipoArbol tipoArbol) {
        this.x = x;
        this.y = y;
        this.tipoArbol = tipoArbol;
    }
    
    public void dibujar() {
        System.out.println("Dibujando " + tipoArbol + " en posición (" + x + ", " + y + ")");
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public TipoArbol getTipoArbol() {
        return tipoArbol;
    }
}
