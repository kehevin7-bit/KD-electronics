package kdelectronics;

public class Producto {
    private String codigo;
    private String nombre;
    private String descripcion;
    private double precioBase;
    private double precioVenta;
    private String categoria;
    private int cantidad;
    private boolean activo;

    public Producto(String codigo, String nombre, String descripcion, double precioBase, double precioVenta, String categoria, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioBase = precioBase;
        this.precioVenta = precioVenta;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.activo = true; // por defecto lo dejamos en activo
    }

    // get o set
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return "\ncodigo: " + codigo +
               "\nnombres: " + nombre +
               "\ndescripcion: " + descripcion +
               "\nprecio base pesos: $" + precioBase +
               "\nprecio Venta pesos: $" + precioVenta +
               "\ncategoria a,b,c: " + categoria +
               "\ncantidad: " + cantidad +
               "\nestado: " + (activo ? "Activo" : "Inactivo");
    }
}
