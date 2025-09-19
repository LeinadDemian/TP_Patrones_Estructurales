package org.example;
import org.example.Adapter.*;
import org.example.Bridge.*;
import org.example.Decorador.*;
import org.example.Facade.*;
import org.example.Flyweight.*;
import org.example.Proxy.*;
import org.example.Composite.*;

public class Main {
    
    public static void main(String[] args) {
        
        System.out.println("PATRONES ESTRUCTURALES\n");
        
        // Ejercicio 1 - Adapter
        System.out.println("1. PATRÓN ADAPTER");
        /*
        Una empresa tiene un sistema que trabaja con una clase ImpresoraPDF que imprime
        documentos PDF.Ahora necesitan también imprimir en impresoras de texto plano, 
        pero sin modificar el sistema existente.  
        */

        //Crear una clase ImpresoraTexto (incompatible con la actual).
        //Usar el patrón Adapter para que el sistema pueda imprimir tanto 
        //en PDF como en texto plano a través de una misma interfaz Impresora.
        /**
        En lugar de pasar el tipo de docmumento como en el ejemplo del pdf 
        lo manejamos con cada tipo como una clase diferente
        */
        Impresora sistema = new SistemaImpresion();

        sistema.imprimir("pdf", "Contrato laboral");
        sistema.imprimir("texto", "Informe de ventas");
        sistema.imprimir("word", "Documento.docx"); // no soportado

        // Ejercicio 2 - Bridge
        System.out.println("\n2. PATRÓN BRIDGE");

        /*
        Un sistema de notificaciones debe enviar mensajes a los usuarios por distintos medios:
            Email y SMS.
        La notificación puede ser de distintos tipos: Alerta, Recordatorio, Promoción.
        
        Consigna:
            Separar las abstracciones (tipos de notificación) de las implementaciones (canales de envío).
            Usar el patrón Bridge para que las notificaciones puedan enviarse por cualquier canal.
         */

         // Crear canales de envío
        CanalEnvio canalEmail = new CanalEmail();
        CanalEnvio canalSMS = new CanalSMS();
        
        // Crear notificaciones con diferentes canales
        Notificacion alertaEmail = new NotificacionAlerta(canalEmail);
        Notificacion recordatorioSMS = new NotificacionRecordatorio(canalSMS);
        Notificacion promocionEmail = new NotificacionPromocion(canalEmail);
        
        // Enviar notificaciones
        alertaEmail.enviarNotificacion("admin@empresa.com");
        recordatorioSMS.enviarNotificacion("+5491123456789");
        promocionEmail.enviarNotificacion("cliente@email.com");
        

        // Ejercicio 3 - Decorator
        System.out.println("\n3. PATRÓN DECORATOR");

        /*
         * Una aplicación de streaming necesita calcular el costo de suscripción de un usuario:
            Plan básico: $1000
            Opcionalmente, puede agregar HD (+$500), UltraHD (+$1000), Descargas Offline (+$700).
            Consigna:
            Usar el patrón Decorator para ir agregando dinámicamente características al plan básico.
            Probar distintas combinaciones (ejemplo: Básico + HD + Descargas).
         */
       
          // Plan básico
        PlanStreaming planBasico = new PlanBasico();
        System.out.println("Plan: " + planBasico.getDescripcion() + ": $" + planBasico.getCosto());
        // Plan básico + HD
        PlanStreaming planHD = new PlanHD(planBasico);
        System.out.println("Plan: " + planHD.getDescripcion() + ": $" + planHD.getCosto());
        // Plan básico + HD + Descargas Offline
        PlanStreaming planCompleto = new PlanDescargasOffline(planHD);
        System.out.println("Plan: " + planCompleto.getDescripcion() + ": $" + planCompleto.getCosto());
        // Plan básico + UltraHD
        PlanStreaming planUltraHD = new PlanUltraHD(planBasico);
        System.out.println("Plan: " + planUltraHD.getDescripcion() + ": $" + planUltraHD.getCosto());
        
        // Ejercicio 4 - Facade
        System.out.println("\n4. PATRÓN FACADE");

        /*
        Ejercicio 4 – Facade
        Una tienda online tiene un proceso de compra que involucra varias clases:
         Carrito (gestiona productos)
         Pago (procesa el pago)
         Envio (coordina la entrega)
        Consigna:
         Implementar un Facade (TiendaFacade) que simplifique todo el proceso en un
        solo método comprar().
         Probar la compra de un producto desde el main usando solamente el Facade.
         */
        
        Carrito carrito = new Carrito();
        Pago pago = new Pago();
        Envio envio = new Envio();    

        TiendaFacade tienda = new TiendaFacade(carrito, pago, envio);
        // Comprar usando el Facade (simplifica todo el proceso)
        boolean compraExitosa = tienda.comprar("Laptop Gaming", "Av. Corrientes 1234, CABA");
        if (compraExitosa) {
            System.out.println("¡Compra realizada con éxito!");
        }
        
        System.out.println("\n5. PATRÓN FLYWEIGHT");
        // Ejercicio 5 - Flyweight
        /*
        * Ejercicio 5 – Flyweight
        Se está desarrollando un juego donde aparecen miles de árboles en el mapa.
        Cada árbol tiene propiedades intrínsecas (tipo de árbol, textura, color) y extrínsecas
        (posición X,Y en el mapa).
        Consigna:
         Implementar el patrón Flyweight para optimizar el uso de memoria.
         Crear una FabricaDeArboles que reutilice los objetos compartidos.
         Simular la creación de 1 millón de árboles con pocos tipos de árbol
         */
        System.out.println("Simulando creación de 1 millón de árboles...");
        
        // Crear algunos árboles con tipos limitados
        String[] tipos = {"Roble", "Pino", "Cedro"};
        String[] texturas = {"Rugosa", "Lisa", "Escamosa"};
        String[] colores = {"Verde", "Marrón", "Gris"};
        
        // Simular creación de muchos árboles (solo mostramos algunos para el ejemplo)
        for (int i = 0; i < 10; i++) {
            String tipo = tipos[i % tipos.length];
            String textura = texturas[i % texturas.length];
            String color = colores[i % colores.length];
            
            TipoArbol tipoArbol = FabricaDeArboles.obtenerTipoArbol(tipo, textura, color);
            Arbol arbol = new Arbol(i * 10, i * 15, tipoArbol);
            arbol.dibujar();
        }
        
        System.out.println("\nTotal de tipos únicos creados: " + FabricaDeArboles.getCantidadTiposUnicos());

        // Ejercicio 6 - Proxy
        /*
        Un sistema de acceso a archivos restringidos tiene la clase ArchivoReal, que abre y lee un archivo.
        Se quiere implementar control de acceso para que solo ciertos usuarios puedan
        abrirlos.
        Consigna:
        Implementar un Proxy (ArchivoProxy) que controle el acceso según permisos
        de usuario.
        Si el usuario no tiene permisos, mostrar un mensaje de acceso denegado.
        */

        System.out.println("\n6. PATRÓN PROXY");
        // Crear usuarios con diferentes permisos
        Usuario admin = new Usuario("Juan", "admin");
        Usuario editor = new Usuario("María", "editor");
        Usuario visitante = new Usuario("Pedro", "visitante");
        
        // Intentar acceder a archivo con diferentes usuarios
        ArchivoProxy archivo1 = new ArchivoProxy("documento_secreto.txt", admin);
        System.out.println("Intento de acceso con usuario admin:");
        archivo1.abrir();
        archivo1.leer();
        archivo1.cerrar();
        
        ArchivoProxy archivo2 = new ArchivoProxy("documento_secreto.txt", editor);
        System.out.println("\nIntento de acceso con usuario editor:");
        archivo2.abrir();
        archivo2.leer();
        
        ArchivoProxy archivo3 = new ArchivoProxy("documento_secreto.txt", visitante);
        System.out.println("\nIntento de acceso con usuario visitante:");
        archivo3.abrir();
        archivo3.leer();
        
        // Ejercicio 7 - Composite
        /*
         * Un sistema gestiona elementos de un menú de restaurante:
        Platos individuales (Plato)
        Menús completos que agrupan varios platos (Menu)
        Consigna:
         Crear una interfaz común ElementoMenu para platos y menús.
         Implementar el patrón Composite para que se puedan manejar platos
        individuales y menús completos de la misma forma.
         Probar en el main creando un menú que contenga varios platos y un submenú
        con otros platos, y mostrar todos los elementos de manera uniforme.
         */
        System.out.println("\n7. PATRÓN COMPOSITE");
       
        Plato plato1 = new Plato("Milanesa con papas", 2500.0);
        Plato plato2 = new Plato("Ensalada César", 1800.0);
        Plato plato3 = new Plato("Pizza Margherita", 2200.0);
        Plato plato4 = new Plato("Hamburguesa Clásica", 2000.0);
        Plato plato5 = new Plato("Pasta Carbonara", 2800.0);
        
        // Crear submenú de postres
        Menu submenuPostres = new Menu("Postres");
        Plato postre1 = new Plato("Tiramisú", 1200.0);
        Plato postre2 = new Plato("Flan casero", 800.0);
        submenuPostres.agregarElemento(postre1);
        submenuPostres.agregarElemento(postre2);
        
        // Crear menú principal
        Menu menuPrincipal = new Menu("Menú del Día");
        menuPrincipal.agregarElemento(plato1);
        menuPrincipal.agregarElemento(plato2);
        menuPrincipal.agregarElemento(plato3);
        menuPrincipal.agregarElemento(submenuPostres);
        
        // Crear menú completo
        Menu menuCompleto = new Menu("Menú Completo");
        menuCompleto.agregarElemento(menuPrincipal);
        menuCompleto.agregarElemento(plato4);
        menuCompleto.agregarElemento(plato5);
        
        // Mostrar todos los elementos de manera uniforme
        menuCompleto.mostrar();
        
        // Mostrar también un plato individual
        System.out.println("Plato individual:");
        plato1.mostrar();
    }
}