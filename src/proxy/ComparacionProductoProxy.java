// Archivo: src/proxy/ComparacionProductoProxy.java

package proxy;

import java.time.LocalDateTime;

public class ComparacionProductoProxy implements IComparacionProducto {
    
    // Referencia al objeto real que debe ser controlado
    private ComparacionProductoReal comparacionReal;

    public ComparacionProductoProxy() {
        // El proxy NO crea el objeto real inmediatamente (podríamos usar inicialización perezosa aquí),
        // pero lo mantiene como referencia.
        this.comparacionReal = new ComparacionProductoReal(); 
    }

    /**
     * El método del Proxy.
     * Añade la lógica de auditoría ANTES de llamar al objeto real.
     */
    @Override
    public void realizarComparacion(String productoA, String productoB, String usuario) {
        
        // --- Lógica de Auditoría (Pre-Operación) ---
        logAuditoria(productoA, productoB, usuario);

        // --- Delegación al Objeto Real ---
        // Pasa el control para ejecutar la lógica de negocio real.
        comparacionReal.realizarComparacion(productoA, productoB, usuario);
    }
    
    /**
     * Lógica adicional insertada por el Proxy.
     */
    private void logAuditoria(String productoA, String productoB, String usuario) {
        String timestamp = LocalDateTime.now().toString();
        System.out.println("\n--- 🕵️ [PROXY] REGISTRO DE AUDITORÍA ---");
        System.out.println("FECHA/HORA: " + timestamp);
        System.out.println("USUARIO: " + usuario);
        System.out.println("ACCIÓN: Solicitud de comparación de productos.");
        System.out.println("PRODUCTOS: " + productoA + " vs " + productoB);
        System.out.println("----------------------------------------");
    }
}