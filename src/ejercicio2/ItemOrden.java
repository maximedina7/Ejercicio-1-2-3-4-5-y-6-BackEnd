package ejercicio2;

public class ItemOrden {
    private Producto producto;
    private int cantidad;

    public ItemOrden(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return producto.getNombre() + " x" + cantidad + " ($" + producto.getPrecio() + " c/u)";
    }
}
