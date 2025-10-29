package observer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import singleton.ConfiguracionBD;

/**
 * PATRÓN OBSERVER
 * ----------------
 * Sujeto principal que mantiene una lista de observadores (clientes suscritos)
 * y los notifica automáticamente cuando hay una nueva promoción.
 */
public class BoletinPromocional implements Sujeto {

    private List<Observador> suscriptores = new ArrayList<>();

    @Override
    public void agregarObservador(Observador observador) {
        suscriptores.add(observador);
    }

    @Override
    public void eliminarObservador(Observador observador) {
        suscriptores.remove(observador);
    }

    @Override
    public void notificarObservadores(String mensaje) {
        for (Observador o : suscriptores) {
            o.actualizar(mensaje);
        }
    }

    // Simula publicación de una promoción nueva en BD
    public void publicarPromocion(String titulo, String descripcion) {
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        String sql = "INSERT INTO promocion (titulo, descripcion) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(config.getUrlConexion(), config.getUsuario(), config.getContrasena());
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, descripcion);
            ps.executeUpdate();

            System.out.println("\n🎉 Nueva promoción publicada: " + titulo);
            notificarObservadores("Nueva promoción disponible: " + titulo + " - " + descripcion);

        } catch (SQLException e) {
            System.out.println("⚠️ Error al publicar promoción: " + e.getMessage());
        }
    }

    // Carga los suscriptores desde la BD
    public void cargarSuscriptoresDesdeBD() {
        ConfiguracionBD config = ConfiguracionBD.getInstancia();
        String sql = "SELECT c.nombre, c.correo FROM cliente c " +
                     "JOIN suscripcion_boletin s ON c.id_cliente = s.id_cliente";

        try (Connection conn = DriverManager.getConnection(config.getUrlConexion(), config.getUsuario(), config.getContrasena());
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                agregarObservador(new ClienteObserver(nombre, correo));
            }

            System.out.println("✅ Suscriptores cargados desde la base de datos: " + suscriptores.size());

        } catch (SQLException e) {
            System.out.println("⚠️ Error al cargar suscriptores: " + e.getMessage());
        }
    }
}
