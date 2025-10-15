
package singleton;

public class ConfiguracionBD {
    // 1. Instancia estática y privada de la propia clase.
    // Se inicializa de forma 'eager' (ansiosa) al cargar la clase.
    private static ConfiguracionBD instancia = new ConfiguracionBD();

    private String url;
    private String usuario;
    private String clave;

    /**
     * 2. Constructor privado. 
     * Esto evita que la clase se pueda instanciar directamente desde fuera.
     */
    private ConfiguracionBD() {
        // Simulación de carga de configuración inicial
        this.url = "jdbc:mysql://localhost:3306/ecommerce_db";
        this.usuario = "admin";
        this.clave = "secreto123";
        System.out.println("✅ [SINGLETON] Se creó la ÚNICA instancia de ConfiguracionBD.");
    }

    /**
     * 3. Método estático y público para obtener la única instancia.
     * Este es el punto de acceso global.
     * @return la única instancia de ConfiguracionBD.
     */
    public static ConfiguracionBD getInstancia() {
        return instancia;
    }

    // Métodos Getter
    public String getUrl() {
        return url;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getClave() {
        return clave;
    }

    // Método de prueba para el Singleton
    public void mostrarDetalles() {
        System.out.println("\n--- Detalles de Configuración BD ---");
        System.out.println("URL: " + this.url);
        System.out.println("Usuario: " + this.usuario);
        System.out.println("Clave: " + this.clave);
        System.out.println("------------------------------------");
    }
}