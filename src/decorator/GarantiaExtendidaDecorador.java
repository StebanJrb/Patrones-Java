package decorator;

/**
 * Decorador que añade garantía extendida al producto.
 */
public class GarantiaExtendidaDecorador extends ProductoDecorador {
    private int mesesExtra;
    private double costoExtra;

    public GarantiaExtendidaDecorador(ProductoComponent producto, int mesesExtra, double costoExtra) {
        super(producto);
        this.mesesExtra = mesesExtra;
        this.costoExtra = costoExtra;
    }

    @Override
    public double getPrecio() {
        return producto.getPrecio() + costoExtra;
    }

    @Override
    public String getDescripcion() {
        return producto.getDescripcion() +
               " | Garantía extendida: +" + mesesExtra + " meses (+$" + costoExtra + ")";
    }
}
