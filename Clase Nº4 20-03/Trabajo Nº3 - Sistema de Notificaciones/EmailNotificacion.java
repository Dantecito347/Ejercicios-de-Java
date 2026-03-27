public class EmailNotificacion implements Notificacion {
    @Override
    public void enviar(String mensaje, int severidad) {
        System.out.println("[EMAIL] Severidad " + severidad + ": " + mensaje);
    }
}
