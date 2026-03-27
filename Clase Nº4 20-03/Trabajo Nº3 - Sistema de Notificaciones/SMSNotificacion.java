public class SMSNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje, int severidad) {
        System.out.println("[SMS] Severidad " + severidad + ": " + mensaje);
    }
}
