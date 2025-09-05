package ejercicio4;

public class HorarioClase {
    private int id;
    private String diaSemana;
    private String horaInicio;
    private String horaFin;
    private int capacidadMaxima;
    private Clase clase;
    private Instructor instructor;

    public HorarioClase(int id, String diaSemana, String horaInicio, String horaFin,
                        int capacidadMaxima, Clase clase, Instructor instructor) {
        this.id = id;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.capacidadMaxima = capacidadMaxima;
        this.clase = clase;
        this.instructor = instructor;
    }

    @Override
    public String toString() {
        return "HorarioClase{id=" + id + ", diaSemana='" + diaSemana +
                "', horaInicio='" + horaInicio + "', horaFin='" + horaFin +
                "', capacidadMaxima=" + capacidadMaxima +
                ", clase=" + clase + ", instructor=" + instructor + "}";
    }
}
