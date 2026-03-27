import java.util.*;
import java.util.stream.*;
import java.time.*;

public class Main {
    public static void main(String[] args) {
        List<Lectura> lecturas = Arrays.asList(
            new Lectura("S1", "Oficina", 22.5, LocalDateTime.of(2026,3,27,10,0)),
            new Lectura("S1", "Oficina", 23.0, LocalDateTime.of(2026,3,27,11,0)),
            new Lectura("S2", "Laboratorio", 30.2, LocalDateTime.of(2026,3,27,9,30)),
            new Lectura("S2", "Laboratorio", 29.8, LocalDateTime.of(2026,3,28,14,0)),
            new Lectura("S3", "Depósito", 18.0, LocalDateTime.of(2026,3,27,8,0))
        );

        Map<String, Double> promedioPorSensor = lecturas.stream()
            .collect(Collectors.groupingBy(Lectura::getSensorId,
                     Collectors.averagingDouble(Lectura::getValor)));
        System.out.println("Promedio por sensor: " + promedioPorSensor);

        Map<LocalDate, Double> promedioPorDia = lecturas.stream()
            .collect(Collectors.groupingBy(l -> l.getTimestamp().toLocalDate(),
                     Collectors.averagingDouble(Lectura::getValor)));
        System.out.println("Promedio por día: " + promedioPorDia);

        double promedioGeneral = lecturas.stream()
            .mapToDouble(Lectura::getValor)
            .average()
            .orElse(0.0);
        System.out.println("Promedio general: " + promedioGeneral);

        List<Lectura> alertas = lecturas.stream()
            .filter(l -> l.getValor() < 20 || l.getValor() > 28)
            .toList();
        System.out.println("Alertas de valores fuera de rango:");
        alertas.forEach(System.out::println);
    }
}

