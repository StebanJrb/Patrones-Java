// Archivo: src/observer/Observer.java

package observer;

/**
 * Interfaz para los Observadores (Suscriptores).
 * Define el método que se llama cuando el Sujeto cambia.
 */
public interface Observer {
    
    /**
     * Método llamado por el Sujeto para notificar un cambio.
     * @param mensaje La nueva promoción o mensaje enviado por el boletín.
     */
    void actualizar(String mensaje);
}