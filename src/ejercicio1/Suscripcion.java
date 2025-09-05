package ejercicio1;

public class Suscripcion {
    private int id;
    private String fechaInicio;
    private EstadoSuscripcion estado;
    private Usuario usuario;
    private Plan plan;

    public Suscripcion(int id, String fechaInicio, EstadoSuscripcion estado, Usuario usuario, Plan plan) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.estado = estado;
        this.usuario = usuario;
        this.plan = plan;
    }

    @Override
    public String toString() {
        return "Suscripcion{id=" + id + ", fechaInicio='" + fechaInicio + "', estado=" + estado +
                ", usuario=" + usuario + ", plan=" + plan + "}";
    }
}
