package org.example.Bridge;

/**
 * Implementación concreta de notificación de tipo Promoción
 */
public class NotificacionPromocion extends Notificacion {
    
    public NotificacionPromocion(CanalEnvio canalEnvio) {
        super(canalEnvio);
    }
    
    @Override
    public void enviarNotificacion(String destinatario) {
        String mensaje = "Esta es una Promocion";
        canalEnvio.enviar(mensaje, destinatario);
    }
}
