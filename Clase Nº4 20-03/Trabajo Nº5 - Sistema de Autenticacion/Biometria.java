public class Biometria implements Autenticador {
    @Override
    public boolean autenticar(String usuario, String credencial) {
        System.out.println("Reconocimiento biométrico...");
        return credencial.equals("HUELLA_OK");
    }
}
