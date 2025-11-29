package model;

import java.util.ArrayList;
import java.util.List;

// POO PRINCIPLE: COMPOSICIÓN - Inventario contiene productos
public class Inventario {
    // ENCAPSULAMIENTO: lista privada de productos
    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    // MVC: Operaciones del Modelo
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    // POO PRINCIPLE: POLIMORFISMO - Recibe Producto o ProductoPerecedero
    public boolean eliminarProducto(int id) {
        return productos.removeIf(p -> p.getId() == id);
    }

    public List<Producto> getProductos() {
        return new ArrayList<>(productos); // Retorna copia para encapsulamiento
    }

    public List<Producto> getProductosPorCategoria(Categoria categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria().equals(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}