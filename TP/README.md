# Trabajo Práctico - Patrones Estructurales

Este proyecto implementa los 7 patrones estructurales de diseño en Java, cada uno con un ejemplo práctico según las consignas del trabajo práctico.

## Estructura del Proyecto

```
src/main/java/org/example/
├── Adapter/          # Patrón Adapter
├── Bridge/           # Patrón Bridge  
├── Composite/        # Patrón Composite
├── Decorador/        # Patrón Decorator
├── Facade/           # Patrón Facade
├── Flyweight/        # Patrón Flyweight
├── Proxy/            # Patrón Proxy
└── Main.java         # Clase principal con ejemplos
```

## Patrones Implementados

### 1. Adapter
**Problema**: Sistema existente con `ImpresoraPDF` necesita imprimir también en `ImpresoraTexto` sin modificar el sistema.

**Solución**: 
- `Impresora`: Interfaz común
- `ImpresoraPDF`: Implementación existente
- `ImpresoraTexto`: Clase incompatible
- `ImpresoraTextoAdapter`: Adapta la interfaz incompatible

### 2. Bridge
**Problema**: Sistema de notificaciones debe enviar por diferentes canales (Email/SMS) y diferentes tipos (Alerta/Recordatorio/Promoción).

**Solución**:
- `CanalEnvio`: Implementación (Email, SMS)
- `Notificacion`: Abstracción (Alerta, Recordatorio, Promoción)
- Separación clara entre abstracción e implementación

### 3. Decorator
**Problema**: Sistema de streaming con plan básico y características opcionales (HD, UltraHD, Descargas Offline).

**Solución**:
- `PlanStreaming`: Interfaz base
- `PlanBasico`: Implementación concreta
- `PlanDecorator`: Clase base abstracta para decoradores
- Decoradores específicos para cada característica

### 4. Facade
**Problema**: Proceso de compra complejo que involucra múltiples clases (Carrito, Pago, Envío).

**Solución**:
- `TiendaFacade`: Simplifica el proceso en un solo método `comprar()`
- Oculta la complejidad del subsistema

### 5. Flyweight
**Problema**: Juego con miles de árboles que comparten propiedades intrínsecas.

**Solución**:
- `TipoArbol`: Propiedades intrínsecas compartidas
- `Arbol`: Propiedades extrínsecas individuales
- `FabricaDeArboles`: Reutiliza objetos compartidos

### 6. Proxy
**Problema**: Sistema de archivos que necesita control de acceso según permisos de usuario.

**Solución**:
- `ArchivoReal`: Clase que realmente maneja archivos
- `ArchivoProxy`: Controla el acceso según permisos
- `Usuario`: Define roles y permisos

### 7. Composite
**Problema**: Sistema de menú de restaurante con platos individuales y menús que contienen otros menús.

**Solución**:
- `ElementoMenu`: Interfaz común
- `Plato`: Hoja (plato individual)
- `Menu`: Compuesto (contiene otros elementos)

## Cómo Ejecutar

1. **Compilar el proyecto**:
   ```bash
   mvn compile
   ```

2. **Ejecutar el programa**:
   ```bash
   mvn exec:java
   ```

## Salida Esperada

El programa ejecutará todos los ejemplos de patrones en secuencia, mostrando:

- **Adapter**: Impresión en PDF y texto plano usando la misma interfaz
- **Bridge**: Notificaciones por Email y SMS de diferentes tipos
- **Decorator**: Planes de streaming con características agregadas dinámicamente
- **Facade**: Proceso de compra simplificado
- **Flyweight**: Optimización de memoria con reutilización de tipos de árbol
- **Proxy**: Control de acceso a archivos según permisos
- **Composite**: Menú de restaurante con platos y submenús

## Tecnologías Utilizadas

- **Java 21**
- **Maven** (gestión de dependencias)
- **Patrones de Diseño Estructurales**

## Autor

Implementado como trabajo práctico para la materia de Patrones de Diseño.
