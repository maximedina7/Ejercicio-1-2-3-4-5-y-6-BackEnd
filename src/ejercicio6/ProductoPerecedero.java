package ejercicio6;

public class ProductoPerecedero extends Producto {
    private String fechaCaducidad;

    public ProductoPerecedero(int id, String nombre, String descripcion, Categoria categoria, String fechaCaducidad) {
        super(id, nombre, descripcion, categoria);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Perecedero{fechaCaducidad='" + fechaCaducidad + "'}";
    }
}
