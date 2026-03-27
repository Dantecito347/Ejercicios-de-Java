import java.util.*;

public class Usuario {
    private String username;
    private Set<Usuario> amigos = new HashSet<>();

    public Usuario(String username) {
        this.username = username;
    }

    public String getUsername() { return username; }

    public void agregarAmigo(Usuario u) {
        amigos.add(u);
    }

    public boolean esAmigoDe(Usuario otro) {
        return amigos.contains(otro);
    }

    public Set<Usuario> getAmigos() {
        return amigos;
    }

    @Override
    public String toString() {
        return username + " -> Amigos: " + amigos.stream()
            .map(a -> a.username)
            .toList();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario otro = (Usuario) obj;
        return Objects.equals(username, otro.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }
}

