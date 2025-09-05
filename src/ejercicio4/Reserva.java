package ejercicio4;

public class Reserva {
    private int id;
    private String fechaReserva;
    private String estado;
    private Socio socio;
    private HorarioClase horario;

    public Reserva(int id, String fechaReserva, String estado, Socio socio, HorarioClase horario) {
        this.id = id;
        this.fechaReserva = fechaReserva;
        this.estado = estado;
        this.socio = socio;
        this.horario = horario;
    }

    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Reserva{id=" + id + ", fechaReserva='" + fechaReserva + "', estado='" + estado +
                "', socio=" + socio + ", horario=" + horario + "}";
    }
}
