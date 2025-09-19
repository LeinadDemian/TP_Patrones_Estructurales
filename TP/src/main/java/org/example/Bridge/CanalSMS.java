package org.example.Bridge;

/**
 * Implementación concreta del canal de envío por SMS
 */
public class CanalSMS implements CanalEnvio {
    
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Canal: SMS\n");
    
    }
}
