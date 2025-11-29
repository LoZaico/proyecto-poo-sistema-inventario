package view;

import model.Producto;
import java.util.List;
import java.util.Scanner;

// MVC PATTERN: Vista - Maneja la entrada/salida con el usuario
public class VistaConsola {
    private Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    // MVC: Métodos de entrada de datos
    public String solicitarString(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public int solicitarInt(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, ingrese un número válido: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return valor;
    }

    public double solicitarDouble(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.print("Por favor, ingrese un número válido: ");
            scanner.next();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer
        return valor;
    }

    // MVC: Métodos de salida de datos
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }

        System.out.println("\n=== LISTA DE PRODUCTOS ===");
        for (Producto p : productos) {
            System.out.printf("ID: %d | %s | $%.2f | Stock: %d | Categoría: %s%n",
                    p.getId(), p.getNombre(), p.calcularPrecioFinal(),
                    p.getStock(), p.getCategoria().getNombre());
        }
    }
}