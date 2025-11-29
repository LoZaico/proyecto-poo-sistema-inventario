package model;

// POO PRINCIPLE: HERENCIA - ProductoPerecedero hereda de Producto
public class ProductoPerecedero extends Producto {
    private String fechaVencimiento;

    public ProductoPerecedero(int id, String nombre, double precio, int stock,
                              double iva, Categoria categoria, String fechaVencimiento) {
        // Llamada al constructor de la clase padre
        super(id, nombre, precio, stock, iva, categoria);
        this.fechaVencimiento = fechaVencimiento;
    }

    // POO PRINCIPLE: POLIMORFISMO - Sobrescritura del método
    @Override
    public double calcularPrecioFinal() {
        // Lógica especial para productos perecederos
        double precioBase = super.calcularPrecioFinal();
        // Aquí puedes agregar descuentos por proximidad a vencimiento
        return precioBase;
    }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}