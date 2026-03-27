import java.time.LocalDateTime;

public class Lectura {
    private String sensorId;
    private String ubicacion;
    private double valor;
    private LocalDateTime timestamp;

    public Lectura(String sensorId, String ubicacion, double valor, LocalDateTime timestamp) {
        this.sensorId = sensorId;
        this.ubicacion = ubicacion;
        this.valor = valor;
        this.timestamp = timestamp;
    }

    public String getSensorId() { return sensorId; }
    public String getUbicacion() { return ubicacion; }
    public double getValor() { return valor; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "Sensor " + sensorId + " (" + ubicacion + ") -> " + valor + " [" + timestamp + "]";
    }
}

