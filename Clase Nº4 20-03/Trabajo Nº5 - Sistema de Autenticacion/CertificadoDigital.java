public class CertificadoDigital implements Autenticador {
    @Override
    public boolean autenticar(String usuario, String credencial) {
        System.out.println("Validando certificado digital...");
        return credencial.equals("CERT_VALIDO");
    }
}
