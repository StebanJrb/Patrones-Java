// Archivo: src/observer/BoletinPromociones.java

package observer;

import java.util.ArrayList;
import java.util.List;

public class BoletinPromociones implements Subject {
    
    private List<Observer> observadores;
    private String ultimaPromocion;

    public BoletinPromociones() {
        this.observadores = new ArrayList<>();
        this.ultimaPromocion = "¡Bienvenido al boletín!";
    }

    @Override
    public void suscribir(Observer o) {
        observadores.add(o);
        System.out.println("➕ " + o.toString() + " se ha suscrito al boletín.");
    }

    @Override
    public void desuscribir(Observer o) {
        observadores.remove(o);
        System.out.println("➖ " + o.toString() + " se ha desuscrito del boletín.");
    }

    @Override
    public void notificarObservadores() {
        System.out.println("\n📣 [BOLETÍN] Notificando a " + observadores.size() + " clientes sobre la nueva promoción...");
        for (Observer observer : observadores) {
            // Llama al método 'actualizar' de cada observador
            observer.actualizar(ultimaPromocion); 
        }
    }
    
    /**
     * Método clave: Cambia el estado del Sujeto y Notifica a todos.
     * @param nuevaPromocion El contenido de la nueva promoción.
     */
    public void publicarNuevaPromocion(String nuevaPromocion) {
        System.out.println("\n📰 [BOLETÍN] ¡Nueva promoción publicada en el E-commerce!");
        this.ultimaPromocion = nuevaPromocion;
        // El cambio de estado activa la notificación
        notificarObservadores();
    }
}