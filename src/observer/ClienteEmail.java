// Archivo: src/observer/ClienteEmail.java

package observer;

public class ClienteEmail implements Observer {
    
    private String email;

    public ClienteEmail(String email) {
        this.email = email;
    }

    /**
     * Lógica ejecutada al recibir una notificación.
     */
    @Override
    public void actualizar(String mensaje) {
        System.out.println("📧 [CLIENTE: " + email + "] Email recibido:");
        System.out.println("  Asunto: ¡Nueva Promoción en E-commerce!");
        System.out.println("  Cuerpo: " + mensaje);
        // Aquí iría la lógica real de envío de emails
    }

    @Override
    public String toString() {
        return "ClienteEmail (" + email + ")";
    }
}