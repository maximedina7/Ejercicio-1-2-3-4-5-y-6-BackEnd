package ejercicio5;

public class Comentario {
    private int id;
    private String texto;
    private String fecha;
    private Usuario usuario;
    private Foto foto;

    public Comentario(int id, String texto, String fecha, Usuario usuario, Foto foto) {
        this.id = id;
        this.texto = texto;
        this.fecha = fecha;
        this.usuario = usuario;
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "Comentario{id=" + id + ", texto='" + texto + "', usuario=" + usuario.getNombreUsuario() + "}";
    }
}
