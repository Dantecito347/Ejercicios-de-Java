import java.util.*;

public class RedSocial {
    private Map<String, Usuario> usuarios = new HashMap<>();

    public void registrarUsuario(String username) {
        usuarios.putIfAbsent(username, new Usuario(username));
    }

    public Usuario buscarUsuario(String username) {
        return usuarios.get(username);
    }

    public void conectarUsuarios(String u1, String u2) {
        Usuario usuario1 = usuarios.get(u1);
        Usuario usuario2 = usuarios.get(u2);
        if (usuario1 != null && usuario2 != null) {
            usuario1.agregarAmigo(usuario2);
            usuario2.agregarAmigo(usuario1);
        }
    }

    public void estadisticas() {
        int totalUsuarios = usuarios.size();
        int totalConexiones = usuarios.values().stream()
            .mapToInt(u -> u.getAmigos().size())
            .sum() / 2;
        double promedioAmigos = usuarios.values().stream()
            .mapToInt(u -> u.getAmigos().size())
            .average()
            .orElse(0.0);

        System.out.println("Total de usuarios: " + totalUsuarios);
        System.out.println("Total de conexiones: " + totalConexiones);
        System.out.println("Promedio de amigos por usuario: " + promedioAmigos);
    }
}
