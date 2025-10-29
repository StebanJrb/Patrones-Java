package decorator;

/**
 * Decorador que agrega el servicio de empaque de regalo al producto.
 */
public class EmpaqueRegaloDecorador extends ProductoDecorador {
    private double costoEmpaque;

    public EmpaqueRegaloDecorador(ProductoComponent producto, double costoEmpaque) {
        super(producto);
        this.costoEmpaque = costoEmpaque;
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio() + costoEmpaque;
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion() +
               " | Incluye empaque de regalo (+$" + costoEmpaque + ")";
    }
}

