package adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Simula una API externa de proveedor que devuelve productos en su propio formato.
 */
public class ProveedorExternoAPI {

    public List<ProveedorExternoProducto> obtenerProductos() {
        List<ProveedorExternoProducto> lista = new ArrayList<>();
        lista.add(new ProveedorExternoProducto("Tablet X-Pro", 800.0, "Tecnología", "Pantalla 12'' 256GB"));
        lista.add(new ProveedorExternoProducto("Auriculares MaxSound", 200.0, "Audio", "Bluetooth 5.3, cancelación activa"));
        lista.add(new ProveedorExternoProducto("Smartwatch Fit+", 150.0, "Wearable", "GPS, ritmo cardíaco, sumergible"));
        return lista;
    }
}

