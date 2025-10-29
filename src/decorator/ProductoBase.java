package decorator;

/**
 * Clase concreta que implementa el componente base (Producto simple).
 */
public class ProductoBase implements ProductoComponent {
    private String nombre;
    private double precio;

    public ProductoBase(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double getPrecio() {
        return precio;
    }

    @Override
    public String getDescripcion() {
        return "Producto: " + nombre + " | Precio base: $" + precio;
    }
}

