package view;

import controller.ProductoController;
import java.util.Scanner;

public class MenuPrincipal {
    private ProductoController productoController;
    private VistaConsola vista;
    private Scanner scanner;

    public MenuPrincipal(ProductoController productoController, VistaConsola vista) {
        this.productoController = productoController;
        this.vista = vista;
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE INVENTARIO ===");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Mostrar Todos los Productos");
            System.out.println("3. Eliminar Producto");
            System.out.println("4. Modificar Stock");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    productoController.crearProducto();
                    break;
                case 2:
                    productoController.listarProductos();
                    break;
                case 3:
                    productoController.eliminarProducto();
                    break;
                case 4:
                    productoController.modificarStock();
                    break;
                case 5:
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 5);
    }
}