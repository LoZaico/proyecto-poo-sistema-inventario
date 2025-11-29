// ARCHITECTURE: Punto de entrada que implementa el patrón MVC

// IMPORTAR LAS CLASES NECESARIAS
import model.Inventario;
import view.VistaConsola;
import view.MenuPrincipal;
import controller.ProductoController;

public class MainApp {
    public static void main(String[] args) {
        // MVC PATTERN: Inicialización de los 3 componentes
        // MODEL
        Inventario inventario = new Inventario();

        // VIEW
        VistaConsola vista = new VistaConsola();

        // CONTROLLER (conecta Model y View)
        ProductoController productoController = new ProductoController(inventario, vista);

        // Iniciar aplicación
        MenuPrincipal menu = new MenuPrincipal(productoController, vista);
        menu.mostrarMenuPrincipal();
    }
}