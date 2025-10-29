package singleton;

/**
 * PATRÓN SINGLETON
 * -----------------
 * Garantiza que solo exista una instancia de la configuración global
 * (por ejemplo, conexión a base de datos o parámetros de entorno).
 * En este caso, la clase ConfiguracionBD centraliza la configuración
 * utilizada en todo el sistema e-commerce.
 */
public class ConfiguracionBD {

    // --- Atributo estático: instancia única ---
    private static ConfiguracionBD instancia;

    // --- Atributos simulados de configuración ---
    private String urlConexion;
    private String usuario;
    private String contrasena;

    // --- Constructor privado ---
    private ConfiguracionBD() {
        // Configuración simulada
        this.urlConexion = "jdbc:mysql://localhost:3306/ecommerce_db";
        this.usuario = "admin";
        this.contrasena = "1234";
        System.out.println("🔧 [Configuración] Conexión establecida a la base de datos.");
    }

    // --- Método de acceso público a la instancia ---
    public static ConfiguracionBD getInstancia() {
        if (instancia == null) {
            synchronized (ConfiguracionBD.class) {
                if (instancia == null) {
                    instancia = new ConfiguracionBD();
                }
            }
        }
        return instancia;
    }

    // --- Métodos de utilidad ---
    public void mostrarDetalles() {
        System.out.println("📡 Configuración actual:");
        System.out.println("   URL BD: " + urlConexion);
        System.out.println("   Usuario: " + usuario);
    }

    public String getUrlConexion() {
        return urlConexion;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasena() {
        return contrasena;
    }
}
