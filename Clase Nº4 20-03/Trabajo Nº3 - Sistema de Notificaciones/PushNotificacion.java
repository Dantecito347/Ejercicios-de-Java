public class PushNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje, int severidad) {
        System.out.println("[PUSH] Severidad " + severidad + ": " + mensaje);
    }
}
