// Archivo: src/proxy/IComparacionProducto.java

package proxy;

public interface IComparacionProducto {
    
    /**
     * Define la operación de comparación de dos productos.
     * @param productoA Primer producto a comparar.
     * @param productoB Segundo producto a comparar.
     * @param usuario El usuario que realiza la comparación (para auditoría/proxy).
     */
    void realizarComparacion(String productoA, String productoB, String usuario);
}