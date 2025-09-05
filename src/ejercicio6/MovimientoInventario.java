package ejercicio6;

public class MovimientoInventario {
    private int id;
    private String fecha;
    private String tipoMovimiento;
    private int cantidad;
    private Producto producto;

    public MovimientoInventario(int id, String fecha, String tipoMovimiento, int cantidad, Producto producto) {
        this.id = id;
        this.fecha = fecha;
        this.tipoMovimiento = tipoMovimiento;
        this.cantidad = cantidad;
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "Movimiento{id=" + id + ", fecha='" + fecha + "', tipo='" + tipoMovimiento +
                "', cantidad=" + cantidad + ", producto=" + producto + "}";
    }
}
