package org.example.Bridge;

/**
 * Implementación concreta del canal de envío por Email
 */
public class CanalEmail implements CanalEnvio {
    
    @Override
    public void enviar(String mensaje, String destinatario) {
        System.out.println("Enviando EMAIL a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Canal: Email\n");
    }
}
