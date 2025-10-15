// Archivo: src/singleton/ComparadorProductos.java

package singleton;

public class ComparadorProductos {

    public void comparar(Producto p1, Producto p2) {
        // 1. Accede a la ÚNICA instancia del Singleton
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        
        System.out.println("\n--- [ComparadorProductos] Iniciando Comparación ---");
        System.out.println("🔌 Usando configuración de DB: " + config.getUrl()); // Uso de la configuración única

        System.out.println("Comparando " + p1.getNombre() + " con " + p2.getNombre() + "...");

        if (p1.getPrecio() > p2.getPrecio()) {
            System.out.println("Resultado: " + p1.getNombre() + " es más caro.");
        } else if (p1.getPrecio() < p2.getPrecio()) {
            System.out.println("Resultado: " + p2.getNombre() + " es más caro.");
        } else {
            System.out.println("Resultado: Ambos productos tienen el mismo precio.");
        }
        System.out.println("--- Comparación Finalizada ---");
    }
}