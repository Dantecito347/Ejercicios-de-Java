import java.util.List;
import java.util.ArrayList;

public class GestorNotificaciones {
    private List<Notificacion> canales = new ArrayList<>();

    public void agregarCanal(Notificacion canal) {
        canales.add(canal);
    }

    public void enviarATodos(String mensaje, int severidadMinima, int severidad) {
        if (severidad >= severidadMinima) {
            for (Notificacion canal : canales) {
                canal.enviar(mensaje, severidad);
            }
        } else {
            System.out.println("Mensaje filtrado por severidad");
        }
    }

    public static void main(String[] args) {
        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarCanal(new EmailNotificacion());
        gestor.agregarCanal(new SMSNotificacion());
        gestor.agregarCanal(new PushNotificacion());

        gestor.enviarATodos("Servidor caído", 2, 3);
        gestor.enviarATodos("Aviso informativo", 2, 1);
    }
}
