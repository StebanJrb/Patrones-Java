# 🛒 Patrones de Diseño de Software

Este proyecto demuestra la implementación de tres patrones de diseño fundamentales en Java, aplicados a casos de uso comunes en una plataforma de E-commerce. El proyecto está estructurado con **Ant** y utiliza una carpeta separada para cada patrón.

## 📁 Estructura del Proyecto

Ecommerce-Patterns-Java/
├── build.xml               # Script de construcción para Ant
├── src/
│   ├── MainApplication.java  # Clase principal para demostrar los patrones
│
│   ├── singleton/
│   │   ├── ConfiguracionBD.java      # Implementación del Patrón Singleton
│   │   ├── Producto.java
│   │   └── ComparadorProductos.java  # Utiliza la instancia única de Singleton
│   │
│   ├── proxy/
│   │   ├── IComparacionProducto.java    # Interfaz
│   │   ├── ComparacionProductoReal.java # Objeto Real (Sujeto)
│   │   └── ComparacionProductoProxy.java# Objeto Intermediario (Proxy)
│   │
│   └── observer/
│       ├── Subject.java            # Interfaz Sujeto/Observable
│       ├── Observer.java           # Interfaz Observador
│       ├── BoletinPromociones.java # Implementación del Sujeto (Observable)
│       └── ClienteEmail.java       # Implementación del Observador
│
└── README.md

## ✨ Patrones de Diseño: Explicación y Aplicación

### 1. Patrón Singleton

* **Breve Explicación:** Es un patrón creacional que asegura que una clase tenga **una única instancia** y proporciona un punto de acceso global a ella.
* **Para qué sirve:** Es útil para manejar recursos compartidos o globales, evitando la creación de múltiples objetos que podrían causar conflictos o consumir demasiados recursos.
* **Caso de Uso (E-commerce):** **Configuración Global para la Comparación de Productos.**
    * La clase `ConfiguracionBD` se implementa como un Singleton para garantizar que todos los componentes, como el `ComparadorProductos`, accedan a la *misma* y *única* configuración de base de datos (credenciales, URL) a lo largo de la ejecución.

### 2. Patrón Proxy

* **Breve Explicación:** Es un patrón estructural que proporciona un **sustituto o intermediario** para otro objeto, controlando el acceso al objeto real.
* **Para qué sirve:** Permite añadir lógica adicional (como seguridad, *logging*, o *caching*) antes o después de acceder al objeto real, sin modificar su código.
* **Caso de Uso (E-commerce):** **Auditoría de Comparación de Productos.**
    * La clase `ComparacionProductoProxy` intercepta la solicitud de comparación. Realiza tareas de **auditoría (registro/logging)** antes de delegar la tarea de comparación real al `ComparacionProductoReal`. Esto añade un control sin ensuciar la lógica de negocio principal.

### 3. Patrón Observer

* **Breve Explicación:** Es un patrón de comportamiento que define una relación de **uno a muchos (Sujeto-Observador)**, donde múltiples objetos (Observadores) son notificados automáticamente cuando el estado de un objeto central (Sujeto) cambia.
* **Para qué sirve:** Se utiliza para implementar sistemas de suscripción/publicación y lograr un **desacoplamiento** entre los componentes.
* **Caso de Uso (E-commerce):** **Suscripción al Boletín de Promociones.**
    * El `BoletinPromociones` es el **Sujeto**. Los `ClienteEmail` son los **Observadores**. Cuando se publica una nueva promoción, el Sujeto notifica a todos los Observadores suscritos para que ejecuten su método de `actualizar()` (enviando el correo electrónico), manteniendo la lógica de la promoción separada de la lógica de notificación.