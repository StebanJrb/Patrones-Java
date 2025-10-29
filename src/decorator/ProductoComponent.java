package decorator;

/**
 * Interfaz base para productos (Componente).
 * Define el comportamiento común que puede extenderse dinámicamente.
 */
public interface ProductoComponent {
    String getNombre();
    double getPrecio();
    String getDescripcion();
}
