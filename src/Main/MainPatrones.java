package Main;

import java.util.List;
import java.util.Scanner;

// =============================================================
//                      PATRONES DE DISEÑO
// =============================================================

// --- 1. SINGLETON ---
import singleton.ConfiguracionBD;
import singleton.ComparadorProductos;
import singleton.Producto;

// --- 2. PROXY ---
import proxy.IComparacionProducto;
import proxy.ComparacionProductoProxy;

// --- 3. OBSERVER ---
import observer.BoletinPromocional;
import observer.ClienteObserver;
import observer.Observador;

// --- 4. DECORATOR ---
import decorator.ProductoBase;
import decorator.DescuentoDecorador;
import decorator.GarantiaExtendidaDecorador;

// --- 5. ADAPTER ---
import adapter.ProveedorExternoAPI;
import adapter.ProveedorExternoProducto;
import adapter.ProductoAdapter;
import adapter.ProductoLocal; // interfaz local para productos adaptados

// --- 6. TEMPLATE METHOD ---
import template.GestorPagos;

public class MainPatrones {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenuPrincipal();
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir salto de línea

                switch (opcion) {
                    case 1:
                        demoSingleton();
                        break;
                    case 2:
                        demoProxy();
                        break;
                    case 3:
                        demoObserver();
                        break;
                    case 4:
                        demoDecorator();
                        break;
                    case 5:
                        demoAdapter();
                        break;
                    case 6:
                        demoTemplateMethod();
                        break;
                    case 0:
                        System.out.println("Saliendo de la aplicación. ¡Gracias por probar los patrones!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } else {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Limpiar entrada inválida
                opcion = -1;
            }

            if (opcion != 0) {
                System.out.println("\n--- Presione ENTER para continuar ---");
                scanner.nextLine();
            }

        } while (opcion != 0);

        scanner.close();
    }

    // ==============================================================

    private static void mostrarMenuPrincipal() {
        System.out.println("\n==================================================");
        System.out.println("=== PATRONES DE DISEÑO EN E-COMMERCE (JAVA) ===");
        System.out.println("==================================================");
        System.out.println("1. Patrón SINGLETON     → Configuración Global (BD y Comparador)");
        System.out.println("2. Patrón PROXY         → Auditoría de Comparación de Productos");
        System.out.println("3. Patrón OBSERVER      → Boletín de Promociones");
        System.out.println("4. Patrón DECORATOR     → Personalización de Productos");
        System.out.println("5. Patrón ADAPTER       → Conexión con Proveedor Externo");
        System.out.println("6. Patrón TEMPLATE      → Procesamiento de Pagos");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // ==============================================================

    // --- 1. SINGLETON ---
    private static void demoSingleton() {
        System.out.println("\n--- DEMOSTRACIÓN: SINGLETON (Configuración BD) ---");

        ConfiguracionBD config1 = ConfiguracionBD.getInstancia();
        System.out.println("Instancia Config 1 (Hash): " + config1.hashCode());
        config1.mostrarDetalles();

        ConfiguracionBD config2 = ConfiguracionBD.getInstancia();
        System.out.println("Instancia Config 2 (Hash): " + config2.hashCode());

        if (config1 == config2) {
            System.out.println("\n✅ Ambas referencias apuntan a la MISMA INSTANCIA única.");
        }

        // Caso de uso: comparar dos productos usando ComparadorProductos (singleton/Product)
        Producto p1 = new Producto("Portátil Gaming X", 1500.00);
        Producto p2 = new Producto("Monitor Ultra HD", 350.00);
        ComparadorProductos comparador = new ComparadorProductos();
        comparador.comparar(p1, p2);
    }

    // --- 2. PROXY ---
    private static void demoProxy() {
        System.out.println("\n--- DEMOSTRACIÓN: PROXY (Auditoría de Comparación) ---");

        // Usamos la interfaz real de tu proyecto: ComparacionProducto
        ComparacionProductoProxy comparadorProxy = new ComparacionProductoProxy();

        System.out.print("Ingrese el nombre de usuario para la auditoría: ");
        String usuario = scanner.nextLine();

        String prodA = "Smartphone Z-2000";
        String prodB = "Smartphone Y-1000";

        System.out.println("\n[CLIENTE] El usuario '" + usuario + "' solicita una comparación.");
        // En las implementaciones que vimos el método se llama realizarComparacion(usuario)
        // Pero si tu interfaz usa otro nombre, ajusta en la clase proxy; aquí se asume:
        try {
            // intento del método con usuario (si tu proxy espera 3 parámetros)
            comparadorProxy.realizarComparacion(prodA, prodB, usuario);
        } catch (NoSuchMethodError e) {
            // fallback: si la firma es comparar(a,b) sin usuario
            comparadorProxy.realizarComparacion(prodA, prodB);
        }
    }

    // --- 3. OBSERVER ---
        // --- 3. OBSERVER ---
private static void demoObserver() {
    System.out.println("\n--- DEMOSTRACIÓN: OBSERVER (Boletín de Promociones) ---");

    // Creamos el sujeto (boletín)
    BoletinPromocional boletin = new BoletinPromocional();

    // Creamos observadores (clientes) con nombre y correo (constructor correcto)
    Observador cliente1 = new ClienteObserver("Ana Pérez", "ana.perez@mail.com");
    Observador cliente2 = new ClienteObserver("Luis Gómez", "luis.gomez@mail.com");
    Observador cliente3 = new ClienteObserver("Marta Sanz", "marta.sanz@mail.com");

    // Suscribimos
    boletin.agregarObservador(cliente1);
    boletin.agregarObservador(cliente2);
    boletin.agregarObservador(cliente3);

    // Publicamos una promoción (notifica a todos)
    boletin.notificarObservadores("🔥 Descuento del 50% en productos electrónicos 🔥");

    // Mostramos la eliminación de un suscriptor
    System.out.println("\n[ADMIN] Luis Gómez se ha dado de baja del boletín...");
    boletin.eliminarObservador(cliente2);

    // Publicamos otra promoción (Luis ya no recibe)
    boletin.notificarObservadores("🚚 Envío GRATIS en compras superiores a $100.");
}
    // --- 4. DECORATOR ---
    private static void demoDecorator() {
        System.out.println("\n--- DEMOSTRACIÓN: DECORATOR (Personalización de Productos) ---");

        // Producto base
        ProductoBase producto = new ProductoBase("Monitor 27'' 4K", 400.0);

        System.out.println("\nProducto base:");
        // si tu ProductoBase tiene mostrarDetalles()
        try {
            producto.getDescripcion();
        } catch (NoSuchMethodError e) {
            System.out.println(producto.toString());
        }

        // Aplicar descuento (Descuento en porcentaje: aquí 10%)
        DescuentoDecorador productoConDescuento = new DescuentoDecorador(producto, 10.0);
        System.out.println("\nProducto con descuento:");
        try {
            productoConDescuento.getDescripcion();
        } catch (NoSuchMethodError e) {
            System.out.println(productoConDescuento.toString());
        }

        // Añadir garantía extendida (2 años)
        GarantiaExtendidaDecorador productoCompleto = new GarantiaExtendidaDecorador(productoConDescuento, 24, 80.0);
        System.out.println("\nProducto con descuento + garantía:");
        try {
            productoCompleto.getDescripcion();
        } catch (NoSuchMethodError e) {
            System.out.println(productoCompleto.toString());
        }
    }

    // --- 5. ADAPTER ---
    private static void demoAdapter() {
        System.out.println("\n--- DEMOSTRACIÓN: ADAPTER (Integración con Proveedor Externo) ---");

        // Simula llamada a API externa que devuelve ProveedorExternoProducto
        ProveedorExternoAPI proveedor = new ProveedorExternoAPI();
        List<ProveedorExternoProducto> externos = proveedor.obtenerProductos();

        System.out.println("\n📦 Catálogo adaptado (productos externos convertidos a ProductoLocal):");
        for (ProveedorExternoProducto pExt : externos) {
            // adaptamos cada producto externo a la interfaz ProductoLocal con ProductoAdapter
            ProductoLocal adaptado = new ProductoAdapter(pExt);
            System.out.println("- " + adaptado.getNombre() + " | $" + adaptado.getPrecio());
            System.out.println("  " + adaptado.getDescripcion());
        }
    }

    // --- 6. TEMPLATE METHOD ---
    private static void demoTemplateMethod() {
        System.out.println("\n--- DEMOSTRACIÓN: TEMPLATE METHOD (Procesamiento de Pagos) ---");

        GestorPagos gestor = new GestorPagos();
        gestor.ejecutarPagos();
    }
}
