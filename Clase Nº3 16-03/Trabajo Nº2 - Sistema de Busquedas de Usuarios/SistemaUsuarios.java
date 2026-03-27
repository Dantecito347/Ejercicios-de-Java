import java.util.HashMap;

public class SistemaUsuarios {
    private HashMap<String, Usuario> usuarios;

    public SistemaUsuarios(){
        this.usuarios = new HashMap<>();
    }

    public void AgregarUsuario(Usuario usuario){
        usuarios.put(usuario.getDni(), usuario);
    }

    public Usuario BuscarPorDni(String dni){
        return usuarios.get(dni);
    }

    public boolean ActualizarUsuario(String dni, Usuario UsuarioActualizado){
        if(usuarios.containsKey(dni)){
            usuarios.put(dni, UsuarioActualizado);
            return true;
        }
        return false;
    }

    public boolean EliminarUsuario(String dni){
        return usuarios.remove(dni) != null;
    }

    public void ListarUsuarios(){
        for(Usuario usuario : usuarios.values()){
            System.out.println(usuario);
        }
    }
}