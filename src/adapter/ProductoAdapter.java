package adapter;

/**
 * Adaptador que convierte objetos de tipo ProveedorExternoProducto
 * en objetos compatibles con la interfaz ProductoLocal.
 */
public class ProductoAdapter implements ProductoLocal {
    private ProveedorExternoProducto productoExterno;

    public ProductoAdapter(ProveedorExternoProducto productoExterno) {
        this.productoExterno = productoExterno;
    }

    @Override
    public String getNombre() {
        return productoExterno.getTitulo();
    }

    @Override
    public double getPrecio() {
        return productoExterno.getCostoUnitario();
    }

    @Override
    public String getCategoria() {
        return productoExterno.getTipo();
    }

    @Override
    public String getDescripcion() {
        return productoExterno.getDetalles();
    }
}

