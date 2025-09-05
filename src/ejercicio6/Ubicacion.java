package ejercicio6;

public class Ubicacion {
    private int id;
    private String nombrePasillo;
    private int numeroEstanteria;

    public Ubicacion(int id, String nombrePasillo, int numeroEstanteria) {
        this.id = id;
        this.nombrePasillo = nombrePasillo;
        this.numeroEstanteria = numeroEstanteria;
    }

    @Override
    public String toString() {
        return "Ubicacion{id=" + id + ", pasillo='" + nombrePasillo +
                "', estanteria=" + numeroEstanteria + "}";
    }
}
