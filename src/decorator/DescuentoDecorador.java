package decorator;

/**
 * Decorador que aplica un descuento porcentual sobre el producto.
 */
public class DescuentoDecorador extends ProductoDecorador {
    private double porcentajeDescuento;

    public DescuentoDecorador(ProductoComponent producto, double porcentajeDescuento) {
        super(producto);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio() * (1 - porcentajeDescuento / 100);
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion() +
               " | Descuento aplicado: " + porcentajeDescuento + "%" +
               " | Precio final: $" + String.format("%.2f", getPrecio());
    }
}

