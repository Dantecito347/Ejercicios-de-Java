import java.util.List;
import java.util.ArrayList;

public class SistemaLogin {
    private List<Autenticador> metodos = new ArrayList<>();

    public void agregarMetodo(Autenticador metodo) {
        metodos.add(metodo);
    }

    public boolean autenticar(String usuario, String credencial) {
        for (Autenticador metodo : metodos) {
            if (metodo.autenticar(usuario, credencial)) {
                System.out.println("Autenticación exitosa con " + metodo.getClass().getSimpleName());
                return true;
            }
        }
        System.out.println("Autenticación fallida");
        return false;
    }

    public static void main(String[] args) {
        SistemaLogin login = new SistemaLogin();
        login.agregarMetodo(new UsuarioContraseña());
        login.agregarMetodo(new OAuthAutenticador());
        login.agregarMetodo(new CertificadoDigital());
        login.agregarMetodo(new Biometria());

        login.autenticar("admin", "1234");
        login.autenticar("usuario", "HUELLA_OK");
    }
}
