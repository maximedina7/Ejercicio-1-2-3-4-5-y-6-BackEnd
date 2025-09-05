package ejercicio6;

public class Inventario {
    private Producto producto;
    private Ubicacion ubicacion;
    private int cantidad;
    private String fechaUltimaActualizacion;

    public Inventario(Producto producto, Ubicacion ubicacion, int cantidad, String fechaUltimaActualizacion) {
        this.producto = producto;
        this.ubicacion = ubicacion;
        this.cantidad = cantidad;
        this.fechaUltimaActualizacion = fechaUltimaActualizacion;
    }

    @Override
    public String toString() {
        return "Inventario{producto=" + producto + ", ubicacion=" + ubicacion +
                ", cantidad=" + cantidad + ", fechaUltimaActualizacion='" + fechaUltimaActualizacion + "'}";
    }
}
