import java.util.*;
import java.time.LocalDateTime;

public class Sala {
    private String nombre;
    private int capacidad;
    private List<String> equipamiento;
    private List<Reserva> reservas;

    public Sala(String nombre, int capacidad, List<String> equipamiento) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.equipamiento = equipamiento;
        this.reservas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public int getCapacidad() { return capacidad; }
    public List<String> getEquipamiento() { return equipamiento; }
    public List<Reserva> getReservas() { return reservas; }

    public boolean reservar(LocalDateTime inicio, LocalDateTime fin) {
        Reserva nueva = new Reserva(inicio, fin);
        for (Reserva r : reservas) {
            if (r.seSuperpone(nueva)) {
                return false;
            }
        }
        reservas.add(nueva);
        return true;
    }

    @Override
    public String toString() {
        return "Sala " + nombre + " (capacidad: " + capacidad + ", equipamiento: " + equipamiento + ") -> Reservas: " + reservas;
    }
}
