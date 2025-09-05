package ejercicio6;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 6: Inventario con Herencia ===");

        Categoria alimentos = new Categoria(1, "Alimentos");
        Categoria electronica = new Categoria(2, "Electrónica");

        ProductoPerecedero leche = new ProductoPerecedero(101, "Leche", "Leche entera 1L", alimentos, "2025-12-01");
        ProductoElectronico laptop = new ProductoElectronico(202, "Laptop", "Laptop Gamer 16GB RAM", electronica, "SN12345", 24);

        alimentos.getProductos().add(leche);
        electronica.getProductos().add(laptop);

        Ubicacion ubicacion1 = new Ubicacion(1, "A", 5);
        Ubicacion ubicacion2 = new Ubicacion(2, "B", 10);

        Inventario inv1 = new Inventario(leche, ubicacion1, 50, "2025-09-01");
        Inventario inv2 = new Inventario(laptop, ubicacion2, 20, "2025-09-01");

        MovimientoInventario mov1 = new MovimientoInventario(1, "2025-09-03", "Entrada", 20, leche);
        MovimientoInventario mov2 = new MovimientoInventario(2, "2025-09-04", "Salida", 5, laptop);

        System.out.println(alimentos);
        System.out.println(electronica);
        System.out.println(inv1);
        System.out.println(inv2);
        System.out.println(mov1);
        System.out.println(mov2);
    }
}
