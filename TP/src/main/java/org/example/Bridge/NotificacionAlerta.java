package org.example.Bridge;

/**
 * Implementación concreta de notificación de tipo Alerta
 */
public class NotificacionAlerta extends Notificacion {
    
    public NotificacionAlerta(CanalEnvio canalEnvio) {
        super(canalEnvio);
    }
    
    @Override
    public void enviarNotificacion(String destinatario) {
        String mensaje = "Esta es una Alerta";
        canalEnvio.enviar(mensaje, destinatario);
    }
}
