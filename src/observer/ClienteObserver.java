package observer;

/**
 * Representa a un cliente que recibe notificaciones
 * cuando hay nuevas promociones disponibles.
 */
public class ClienteObserver implements Observador {
    private String nombre;
    private String correo;

    public ClienteObserver(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("📧 Notificando a " + nombre + " (" + correo + "): " + mensaje);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}
