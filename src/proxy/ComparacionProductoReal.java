// Archivo: src/proxy/ComparacionProductoReal.java

package proxy;

public class ComparacionProductoReal implements IComparacionProducto {

    /**
     * Simula una operación de comparación de productos compleja y costosa en recursos.
     */
    @Override
    public void realizarComparacion(String productoA, String productoB, String usuario) {
        System.out.println("\n⏳ [OBJETO REAL] Iniciando lógica de comparación de productos...");
        
        // Simulación de un procesamiento largo de la comparación de datos
        try {
            Thread.sleep(1500); // 1.5 segundos de retraso simulado
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ [OBJETO REAL] Comparación completada entre '" + productoA + "' y '" + productoB + "'.");
        System.out.println("Resultado de la lógica de negocio enviado al cliente.");
    }
}