package adapter;

public class ProductoBaseLocal implements ProductoLocal {
    private String nombre;
    private double precio;
    private String categoria;
    private String descripcion;

    public ProductoBaseLocal(String nombre, double precio, String categoria, String descripcion) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double getPrecio() { return precio; }

    @Override
    public String getCategoria() { return categoria; }

    @Override
    public String getDescripcion() { return descripcion; }
}

