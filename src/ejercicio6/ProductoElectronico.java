package ejercicio6;

public class ProductoElectronico extends Producto {
    private String serialNumber;
    private int garantiaMeses;

    public ProductoElectronico(int id, String nombre, String descripcion, Categoria categoria,
                               String serialNumber, int garantiaMeses) {
        super(id, nombre, descripcion, categoria);
        this.serialNumber = serialNumber;
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String toString() {
        return super.toString() + " -> Electronico{serial='" + serialNumber +
                "', garantia=" + garantiaMeses + " meses}";
    }
}
