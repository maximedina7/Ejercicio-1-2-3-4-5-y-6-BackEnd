package ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String bio;
    private List<Foto> fotosSubidas = new ArrayList<>();
    private List<Usuario> seguidos = new ArrayList<>();
    private List<Foto> fotosGustadas = new ArrayList<>();

    public Usuario(int id, String nombreUsuario, String bio) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.bio = bio;
    }

    public void seguir(Usuario u) {
        seguidos.add(u);
    }

    public void subirFoto(Foto f) {
        fotosSubidas.add(f);
    }

    public void darLike(Foto f) {
        fotosGustadas.add(f);
        f.getLikes().add(this);
    }

    public String getNombreUsuario() { return nombreUsuario; }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", usuario='" + nombreUsuario + "', bio='" + bio + "'}";
    }
}
