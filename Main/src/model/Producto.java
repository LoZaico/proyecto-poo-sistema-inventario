package model;

// POO PRINCIPLE: ABSTRACCIÓN - Representa un producto del mundo real
// POO PRINCIPLE: ENCAPSULAMIENTO - Atributos privados con getters/setters
public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private double iva;
    private Categoria categoria;

    public Producto(int id, String nombre, double precio, int stock, double iva, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.iva = iva;
        this.categoria = categoria;
    }

    // POO PRINCIPLE: POLIMORFISMO - Método que puede ser sobrescrito
    public double calcularPrecioFinal() {
        return precio * (1 + iva);
    }

    // ENCAPSULAMIENTO: Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public Categoria getCategoria() { return categoria; }
}