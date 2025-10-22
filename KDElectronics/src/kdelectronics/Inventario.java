package kdelectronics;

import java.util.ArrayList;

public class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    //registro del producto
    public void agregarProducto(Producto producto) {
        productos.add(producto);
        System.out.println(" hemos agregado el producto correctamente.");
    }

    //lector de codigo
    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    
    //es el modificador o actualizador de datos
    public boolean actualizarProducto(String codigo, String nombre, String descripcion, double precioBase, double precioVenta, String categoria, int cantidad) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null && p.isActivo()) {
            p.setNombre(nombre);
            p.setDescripcion(descripcion);
            p.setPrecioBase(precioBase);
            p.setPrecioVenta(precioVenta);
            p.setCategoria(categoria);
            p.setCantidad(cantidad);
            System.out.println("correccion de el producto.");
            return true;
        }
        return false;
    }

    //elimina un producto 
    public boolean eliminarProducto(String codigo) {
        Producto p = buscarPorCodigo(codigo);
        if (p != null && p.isActivo()) {
            p.setActivo(false);
            System.out.println("este producto se elimina.");
            return true;
        }
        return false;
    }
}
