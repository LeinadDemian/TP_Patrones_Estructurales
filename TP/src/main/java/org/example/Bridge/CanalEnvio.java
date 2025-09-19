package org.example.Bridge;

/**
 * Implementación del canal de envío
 * Define la interfaz para los diferentes canales (Email, SMS)
 */
public interface CanalEnvio {
    void enviar(String mensaje, String destinatario);
}
