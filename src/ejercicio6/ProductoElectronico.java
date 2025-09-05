// Archivo: ProductoElectronico.java
package ejercicio6;

public class ProductoElectronico extends Producto {
    private String serialNumber;
    private int garantia; // en meses

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public int getGarantia() { return garantia; }
    public void setGarantia(int garantia) { this.garantia = garantia; }
}
