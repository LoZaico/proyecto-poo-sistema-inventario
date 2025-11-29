package controller;

import model.*;
import view.VistaConsola;

// MVC PATTERN: Controlador - Maneja la lógica de aplicación
public class ProductoController {
    // MVC: Referencias al Modelo y Vista
    private Inventario inventario;
    private VistaConsola vista;

    public ProductoController(Inventario inventario, VistaConsola vista) {
        this.inventario = inventario;
        this.vista = vista;
    }

    // MVC: Acción que coordina Modelo y Vista
    public void crearProducto() {
        try {
            // VIEW: Solicitar datos al usuario
            String nombre = vista.solicitarString("Nombre del producto: ");
            double precio = vista.solicitarDouble("Precio: ");
            int stock = vista.solicitarInt("Stock inicial: ");
            double iva = vista.solicitarDouble("IVA (ej: 0.19 para 19%): ");
            String nombreCategoria = vista.solicitarString("Categoría: ");

            // MODEL: Crear y guardar el producto
            Categoria categoria = new Categoria(nombreCategoria);
            Producto nuevoProducto = new Producto(
                    generarId(), nombre, precio, stock, iva, categoria
            );

            inventario.agregarProducto(nuevoProducto);

            // VIEW: Mostrar resultado al usuario
            vista.mostrarMensaje("✅ Producto agregado exitosamente!");

        } catch (Exception e) {
            vista.mostrarMensaje("❌ Error al crear producto: " + e.getMessage());
        }
    }

    public void listarProductos() {
        // MODEL: Obtener datos
        List<Producto> productos = inventario.getProductos();

        // VIEW: Mostrar datos
        vista.mostrarProductos(productos);
    }

    public void eliminarProducto() {
        int id = vista.solicitarInt("ID del producto a eliminar: ");
        boolean eliminado = inventario.eliminarProducto(id);

        if (eliminado) {
            vista.mostrarMensaje("✅ Producto eliminado correctamente");
        } else {
            vista.mostrarMensaje("❌ Producto no encontrado");
        }
    }

    private int generarId() {
        return (int) (System.currentTimeMillis() % 10000); // ID único simple
    }
}