package adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que integra el catálogo local con los productos de proveedores externos.
 */
public class CatalogoIntegrado {

    public void mostrarCatalogoIntegrado() {
        System.out.println("\n📦 Mostrando catálogo combinado de productos locales + externos:");

        // Simular productos locales
        List<ProductoLocal> catalogo = new ArrayList<>();
        catalogo.add(new ProductoBaseLocal("Portátil UltraBook", 1200.0, "Tecnología", "Ligero y potente"));
        catalogo.add(new ProductoBaseLocal("Teclado Mecánico RGB", 100.0, "Periféricos", "Switches rojos silenciosos"));

        // Adaptar productos externos
        ProveedorExternoAPI proveedorAPI = new ProveedorExternoAPI();
        for (ProveedorExternoProducto pExt : proveedorAPI.obtenerProductos()) {
            catalogo.add(new ProductoAdapter(pExt));
        }

        // Mostrar todos los productos (locales + externos adaptados)
        for (ProductoLocal p : catalogo) {
            System.out.println("- " + p.getNombre() + " | $" + p.getPrecio() + " | " + p.getCategoria());
            System.out.println("  Descripción: " + p.getDescripcion());
        }
    }
}

