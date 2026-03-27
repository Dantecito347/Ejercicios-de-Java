import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Sala salaA = new Sala("Conferencia A", 20, Arrays.asList("Proyector", "Pizarra"));
        Sala salaB = new Sala("Conferencia B", 50, Arrays.asList("Pantalla LED", "Sonido"));
        Sala salaC = new Sala("Conferencia C", 10, Arrays.asList("Pizarra"));

        List<Sala> salas = Arrays.asList(salaA, salaB, salaC);

        salaA.reservar(LocalDateTime.of(2026,3,27,10,0), LocalDateTime.of(2026,3,27,12,0));
        boolean r2 = salaA.reservar(LocalDateTime.of(2026,3,27,11,0), LocalDateTime.of(2026,3,27,13,0)); // solapada

        System.out.println("Reserva solapada en sala A: " + r2);

        List<Sala> resultado = buscarSalas(salas, 15, "Proyector");
        System.out.println("Salas con capacidad >= 15 y Proyector:");
        resultado.forEach(System.out::println);

        System.out.println("Historial de reservas en sala A:");
        salaA.getReservas().forEach(System.out::println);
    }

    public static List<Sala> buscarSalas(List<Sala> salas, int capacidadMinima, String equipamiento) {
        return salas.stream()
            .filter(s -> s.getCapacidad() >= capacidadMinima && s.getEquipamiento().contains(equipamiento))
            .toList();
    }
}
