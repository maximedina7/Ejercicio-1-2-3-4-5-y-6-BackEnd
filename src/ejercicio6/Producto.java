package ejercicio6;

public class Producto {
    protected int id;
    protected String nombre;
    protected String descripcion;
    protected Categoria categoria;

    public Producto(int id, String nombre, String descripcion, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", nombre='" + nombre + "', descripcion='" + descripcion +
                "', categoria=" + (categoria != null ? categoria.getNombre() : "Sin categoría") + "}";
    }
}
