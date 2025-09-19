package org.example.Facade;

/**
 * Clase que coordina la entrega
 */
public class Envio {
    
    public void coordinarEnvio(String direccion) {
        System.out.println("Coordinando envío a: " + direccion);
        System.out.println("Asignando transportista...");

    }
    
    public void enviarConfirmacion() {
        System.out.println("Envio Confirmado");
    }
}
