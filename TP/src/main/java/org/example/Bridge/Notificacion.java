package org.example.Bridge;

/**
 * Abstracción de notificación
 * Define los tipos de notificación (Alerta, Recordatorio, Promoción)
 */
public abstract class Notificacion {
    
    protected CanalEnvio canalEnvio;
    
    public Notificacion(CanalEnvio canalEnvio) {
        this.canalEnvio = canalEnvio;
    }
    
    public abstract void enviarNotificacion(String destinatario);
}
