package decorator;

/**
 * Clase abstracta Decorador: envuelve un ProductoComponent
 * y delega el comportamiento base, permitiendo extenderlo.
 */
public abstract class ProductoDecorador implements ProductoComponent {
    protected ProductoComponent producto;

    public ProductoDecorador(ProductoComponent producto) {
        this.producto = producto;
    }

    @Override
    public String getNombre() {
        return producto.getNombre();
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion();
    }
}

