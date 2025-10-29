// Archivo: src/singleton/ComparadorProductos.java

package singleton;

/**
 * Clase ComparadorProductos
 * --------------------------
 * Simula una operación que requiere acceso a la configuración global
 * (por ejemplo, para consultar información adicional en la BD).
 * Aquí se muestra cómo el Singleton puede ser reutilizado por distintos
 * componentes del sistema.
 */
public class ComparadorProductos {

    public void comparar(Producto p1, Producto p2) {
        System.out.println("\n[COMPARADOR] Iniciando comparación de productos...");

        // Accede a la configuración global del sistema
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        System.out.println("[COMPARADOR] Usando configuración de BD: " + config.getUrlConexion());

        System.out.println("\n🆚 Comparando productos:");
        System.out.println("Producto A: " + p1);
        System.out.println("Producto B: " + p2);

        if (p1.getPrecio() < p2.getPrecio()) {
            System.out.println("➡️ El producto más económico es: " + p1.getNombre());
        } else if (p1.getPrecio() > p2.getPrecio()) {
            System.out.println("➡️ El producto más económico es: " + p2.getNombre());
        } else {
            System.out.println("⚖️ Ambos productos tienen el mismo precio.");
        }

        System.out.println("[COMPARADOR] Comparación completada.\n");
    }
}