public class UsuarioContraseña implements Autenticador {
    @Override
    public boolean autenticar(String usuario, String credencial) {
        return usuario.equals("admin") && credencial.equals("1234");
    }
}
