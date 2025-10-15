package Main;

import java.util.Scanner;
// Importar todas las clases de patrones
import singleton.ConfiguracionBD;
import singleton.ComparadorProductos;
import singleton.Producto;

import proxy.IComparacionProducto;
import proxy.ComparacionProductoProxy;

import observer.BoletinPromociones;
import observer.ClienteEmail;
import observer.Observer;

public class MainPatrones {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenuPrincipal();
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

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
                    case 0:
                        System.out.println("Saliendo de la aplicación. ¡Gracias!");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } else {
                System.out.println("Entrada no válida. Por favor, ingrese un número.");
                scanner.nextLine(); // Consumir la entrada no válida
                opcion = -1;
            }
            System.out.println("\n--- Presione ENTER para continuar ---");
            scanner.nextLine();

        } while (opcion != 0);

        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n==================================================");
        System.out.println("=== PATRONES DE DISEÑO EN E-COMMERCE (JAVA) ===");
        System.out.println("==================================================");
        System.out.println("1. Probar Patrón SINGLETON (Configuración Global)");
        System.out.println("2. Probar Patrón PROXY (Auditoría de Comparación)");
        System.out.println("3. Probar Patrón OBSERVER (Suscripción a Boletín)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    // --- Implementación de la Demo Singleton ---
    private static void demoSingleton() {
        System.out.println("\n--- DEMOSTRACIÓN: SINGLETON (Configuración BD) ---");
        
        // La primera llamada crea la instancia
        System.out.println("[CLIENTE 1] Solicitando configuración de BD...");
        ConfiguracionBD config1 = ConfiguracionBD.getInstancia();
        System.out.println("Instancia 1 (Hash): " + config1.hashCode());
        config1.mostrarDetalles();
        
        // La segunda llamada devuelve la misma instancia
        System.out.println("\n[CLIENTE 2] Solicitando configuración de BD otra vez...");
        ConfiguracionBD config2 = ConfiguracionBD.getInstancia();
        System.out.println("Instancia 2 (Hash): " + config2.hashCode());

        if (config1 == config2) {
            System.out.println("\n🔑 Éxito: Ambas referencias apuntan a la MISMA INSTANCIA única.");
        }

        // Uso en el caso de E-commerce
        Producto portatil = new Producto("Portátil Gaming X", 1500.00);
        Producto monitor = new Producto("Monitor Ultra HD", 350.00);
        
        ComparadorProductos comparador = new ComparadorProductos();
        comparador.comparar(portatil, monitor);
    }

    // --- Implementación de la Demo Proxy ---
    private static void demoProxy() {
        System.out.println("\n--- DEMOSTRACIÓN: PROXY (Auditoría de Comparación) ---");
        
        // El cliente usa la interfaz, pero instancia el Proxy.
        IComparacionProducto comparadorProxy = new ComparacionProductoProxy();

        System.out.print("Ingrese el nombre de usuario para la auditoría: ");
        String usuario = scanner.nextLine();
        
        String prodA = "Smartphone Z-2000";
        String prodB = "Smartphone Y-1000";

        System.out.println("\n[CLIENTE] El usuario '" + usuario + "' solicita una comparación.");
        
        // El Proxy intercepta la llamada, hace el log de auditoría y luego delega al objeto real.
        comparadorProxy.realizarComparacion(prodA, prodB, usuario);
    }

    // --- Implementación de la Demo Observer ---
    private static void demoObserver() {
        System.out.println("\n--- DEMOSTRACIÓN: OBSERVER (Suscripción a Boletín) ---");

        // 1. Crear el Sujeto (el boletín)
        BoletinPromociones boletin = new BoletinPromociones();

        // 2. Crear Observadores (clientes)
        Observer cliente1 = new ClienteEmail("ana.perez@mail.com");
        Observer cliente2 = new ClienteEmail("luis.gomez@mail.com");
        Observer cliente3 = new ClienteEmail("marta.sanz@mail.com");

        // 3. Suscribir Observadores
        boletin.suscribir(cliente1);
        boletin.suscribir(cliente2);
        boletin.suscribir(cliente3);

        // 4. Publicar la primera promoción: Notifica a todos
        boletin.publicarNuevaPromocion("¡Oferta 50% de Descuento en Electrónica!");
        
        // 5. Un cliente se desuscribe
        System.out.println("\n[ADMIN] Luis Gómez se da de baja del boletín.");
        boletin.desuscribir(cliente2);

        // 6. Publicar otra promoción: Solo notifica a los restantes
        boletin.publicarNuevaPromocion("¡Envío GRATIS en pedidos superiores a $100!");
    }
}
