package adapter;

/**
 * Representa un producto recibido de un sistema externo (proveedor).
 * Su estructura NO es compatible con la de nuestro sistema.
 */
public class ProveedorExternoProducto {
    private String titulo;
    private double costoUnitario;
    private String tipo;
    private String detalles;

    public ProveedorExternoProducto(String titulo, double costoUnitario, String tipo, String detalles) {
        this.titulo = titulo;
        this.costoUnitario = costoUnitario;
        this.tipo = tipo;
        this.detalles = detalles;
    }

    // Métodos del proveedor externo
    public String getTitulo() { return titulo; }
    public double getCostoUnitario() { return costoUnitario; }
    public String getTipo() { return tipo; }
    public String getDetalles() { return detalles; }
}

