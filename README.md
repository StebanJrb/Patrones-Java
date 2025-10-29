# 🛒 Patrones de Diseño de Software

Este proyecto demuestra la implementación de patrones de diseño fundamentales en Java, aplicados a casos de uso comunes en una plataforma de E-commerce. El proyecto está estructurado con **Ant** y utiliza una carpeta separada para cada patrón.

---

## 📁 Estructura del Proyecto

El árbol de directorios está organizado por patrón de diseño para una mejor comprensión.

Patrones-Java/
├── build.xml                       # Script de construcción para Ant
├── src/
│   ├── MainApplication.java        # Clase principal para demostrar los patrones
│   │
│   ├── adapter/
│   │   ├── CatalogoIntegrado.java    # Implementa la interfaz para la integración
│   │   ├── ProductoAdapter.java      # Implementación del Patrón Adapter
│   │   ├── ProductoBaseLocal.java    # Producto original del sistema
│   │   ├── ProductoLocal.java
│   │   ├── ProveedorExternoAPI.java  # Clase incompatible (Adaptee)
│   │   └── ProveedorExternoProducto.java
│   │
│   ├── decorator/
│   │   ├── DescuentoDecorator.java   # Decorador concreto: Añade descuento
│   │   ├── EmpaqueRegaloDecorator.java # Decorador concreto: Añade empaque
│   │   ├── GarantiaExtendidaDecorator.java # Decorador concreto: Añade garantía
│   │   ├── ProductoBase.java         # Componente Concreto (Producto base)
│   │   ├── ProductoComponent.java    # Interfaz del Componente
│   │   └── ProductoDecorator.java    # Clase base del Decorador
│   │
│   ├── observer/
│   │   ├── BoletinPromocional.java   # Implementación del Sujeto (Observable)
│   │   ├── ClienteObserver.java      # Implementación del Observador
│   │   ├── Observador.java           # Interfaz Observador
│   │   └── Sujeto.java               # Interfaz Sujeto/Observable
│   │
│   ├── proxy/
│   │   ├── ComparacionProductoProxy.java # Objeto Intermediario (Proxy)
│   │   ├── ComparacionProductoReal.java  # Objeto Real (Sujeto)
│   │   └── IComparacionProducto.java     # Interfaz
│   │
│   ├── singleton/
│   │   ├── ComparadorProductos.java  # Utiliza la instancia única de Singleton
│   │   ├── ConfiguracionBD.java    # Implementación del Patrón Singleton
│   │   └── Producto.java
│   │
│   └── template/
│       ├── GestorPagos.java          # Clase concreta: Implementa PayPal
│       ├── PagoPayPal.java           # Clase concreta: Implementa Tarjeta
│       ├── PagoTarjeta.java
│       └── PagoTemplate.java         # Clase abstracta del Patrón Template Method
│
└── README.md
## ✨ Patrones de Diseño: Explicación y Aplicación

### 1. Patrón Singleton 🥇

Asegura que una clase tenga **una única instancia** y proporciona un punto de acceso global a ella. Útil para la gestión de recursos compartidos o configuraciones globales (`ConfiguracionBD`).

### 2. Patrón Proxy 🛡️

Proporciona un **sustituto o intermediario** para otro objeto, controlando el acceso al objeto real. Se usa para añadir lógica adicional como **auditoría** o seguridad (`ComparacionProductoProxy`).

### 3. Patrón Observer 🔔

Define una relación de **uno a muchos (Sujeto-Observador)**. Los observadores son notificados automáticamente cuando el estado del Sujeto cambia, logrando **desacoplamiento** (`BoletinPromocional` notifica a los `ClienteObserver`).

### 4. Patrón Adapter 🔌

Permite que la interfaz de una clase existente (**Adaptee**) se use como otra interfaz (**Target**). Útil para integrar sistemas incompatibles (adaptar un `ProveedorExternoAPI` al formato `ProductoLocal`).

### 5. Patrón Decorator 🎁

Permite adjuntar **responsabilidades adicionales** a un objeto de forma dinámica sin modificar su código base. Se usa para añadir características opcionales como descuentos o garantías (`DescuentoDecorator`).

### 6. Patrón Template Method 🧱

Define el esqueleto de un algoritmo en una operación, delegando la implementación de ciertos pasos a las subclases. Ideal para estandarizar un **flujo de trabajo** como el proceso de pago (`PagoTemplate`).