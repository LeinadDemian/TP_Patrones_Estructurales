package org.example.Facade;

/**
 * Facade que simplifica el proceso de compra
 * Implementa el patrón Facade para ocultar la complejidad del sistema
 */
public class TiendaFacade {
    
    private Carrito carrito;
    private Pago pago;
    private Envio envio;
    
    public TiendaFacade(Carrito carrito, Pago pago, Envio envio) {
        this.carrito = carrito;
        this.pago = pago;
        this.envio = envio;
    }
    
    /**
     * Método que simplifica todo el proceso de compra
     * return true si la compra fue exitosa
     */
    public boolean comprar(String producto, String direccion) {
        System.out.println("INICIANDO PROCESO DE COMPRA");
        
        // Paso 1: Agregar producto al carrito
        carrito.agregarProducto(producto);
        carrito.calcularTotal();
        
        // Paso 2: Procesar pago
        double monto = 1500.0; // Monto fijo para el ejemplo
        boolean pagoExitoso = pago.procesarPago(monto);
        
        if (!pagoExitoso) {
            System.out.println("Error en el pago. Compra cancelada.");
            return false;
        }
        
        // Paso 3: Coordinar envío
        envio.coordinarEnvio(direccion);
        envio.enviarConfirmacion();
        
        System.out.println("COMPRA COMPLETADA EXITOSAMENTE");
        return true;
    }
}
