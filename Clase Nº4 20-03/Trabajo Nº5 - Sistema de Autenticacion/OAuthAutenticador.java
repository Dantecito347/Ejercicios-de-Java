public class OAuthAutenticador implements Autenticador {
    @Override
    public boolean autenticar(String usuario, String credencial) {
        System.out.println("Autenticación vía OAuth simulada");
        return true;
    }
}
