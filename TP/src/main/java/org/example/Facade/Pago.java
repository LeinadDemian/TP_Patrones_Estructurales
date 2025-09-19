package org.example.Facade;

/**
 * Clase que procesa los pagos
 */
public class Pago {
    
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago de $" + monto);
        System.out.println("Pago procesado exitosamente");
        return true;
    }
    
}
