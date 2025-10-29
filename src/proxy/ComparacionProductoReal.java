package proxy;

import singleton.ConfiguracionBD;

/**
 * Clase real que realiza la comparación de productos.
 * Aquí se encuentra la lógica "auténtica" del proceso.
 */
public class ComparacionProductoReal implements IComparacionProducto {

    @Override
    public void realizarComparacion(String productoA, String productoB, String usuario) {
        System.out.println("[SERVICIO REAL] Comparando productos:");
        System.out.println("🧩 Producto A: " + productoA);
        System.out.println("🧩 Producto B: " + productoB);

        // Simulación de lógica de comparación
        System.out.println("Resultado: \"" + productoA + "\" tiene más popularidad que \"" + productoB + "\"");

        // Accede a la configuración global (Singleton)
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        System.out.println("[INFO] Configuración usada: " + config.getUrlConexion());
    }
}
