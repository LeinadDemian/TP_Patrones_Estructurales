package org.example.Bridge;

/**
 * Implementación concreta de notificación de tipo Recordatorio
 */
public class NotificacionRecordatorio extends Notificacion {
    
    public NotificacionRecordatorio(CanalEnvio canalEnvio) {
        super(canalEnvio);
    }
    
    @Override
    public void enviarNotificacion(String destinatario) {
        String mensaje = "Este es  un Recordatorio";
        canalEnvio.enviar(mensaje, destinatario);
    }
}
