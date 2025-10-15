// Archivo: src/observer/Subject.java

package observer;

/**
 * Interfaz para el Sujeto (Observable).
 * Define los métodos para añadir, eliminar y notificar observadores.
 */
public interface Subject {
    
    void suscribir(Observer o);
    
    void desuscribir(Observer o);
    
    void notificarObservadores();
}