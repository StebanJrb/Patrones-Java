package proxy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import singleton.ConfiguracionBD;

/**
 * PATRÓN PROXY
 * -------------
 * Controla el acceso al objeto real de comparación.
 * Realiza auditoría y validaciones antes de delegar la acción.
 */
public class ComparacionProductoProxy implements IComparacionProducto {

    private ComparacionProductoReal comparadorReal;

    public ComparacionProductoProxy() {
        this.comparadorReal = new ComparacionProductoReal();
    }

    @Override
    public void realizarComparacion(String productoA, String productoB, String usuario) {
        System.out.println("[PROXY] Interceptando solicitud de comparación...");

        if (validarUsuario(usuario)) {
            registrarAuditoria(usuario, productoA, productoB);
            comparadorReal.realizarComparacion(productoA, productoB, usuario);
        } else {
            System.out.println("🚫 Acceso denegado. Usuario '" + usuario + "' no autorizado para comparar productos.");
        }
    }

    // --- Simula una validación simple de usuario ---
    private boolean validarUsuario(String usuario) {
        return usuario != null && !usuario.trim().isEmpty();
    }

    // --- Inserta la auditoría en la base de datos ---
    private void registrarAuditoria(String usuario, String productoA, String productoB) {
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        String url = config.getUrlConexion();
        String user = config.getUsuario();
        String pass = config.getContrasena();

        String sql = "INSERT INTO comparacion_auditoria (usuario, producto_a, producto_b) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, productoA);
            ps.setString(3, productoB);
            ps.executeUpdate();

            System.out.println("[PROXY] ✅ Auditoría registrada exitosamente en la base de datos.");

        } catch (SQLException e) {
            System.out.println("[PROXY] ⚠️ Error al registrar auditoría: " + e.getMessage());
        }
    }

    public void realizarComparacion(String prodA, String prodB) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
