package proxy;

/**
 * Interfaz que define la acción de comparar productos.
 * El Proxy y el objeto real implementan esta interfaz
 * para garantizar la intercambiabilidad.
 */
public interface IComparacionProducto {
    void realizarComparacion(String productoA, String productoB, String usuario);
}