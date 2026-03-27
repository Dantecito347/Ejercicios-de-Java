import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Evento> eventos = new ArrayList<>();

        Evento e1 = new Evento("Conferencia Java", "2026-04-10", "Tecnología");
        Evento e2 = new Evento("Torneo de Ajedrez", "2026-05-01", "Deporte");
        Evento e3 = new Evento("Feria del Libro", "2026-06-15", "Cultura");

        e1.agregarParticipante("12345678A");
        e1.agregarParticipante("87654321B");
        e1.agregarParticipante("12345678A");

        e2.agregarParticipante("11111111C");
        e2.agregarParticipante("22222222D");

        e3.agregarParticipante("33333333E");
        e3.agregarParticipante("44444444F");
        e3.agregarParticipante("55555555G");

        eventos.add(e1);
        eventos.add(e2);
        eventos.add(e3);

        System.out.println("Lista de eventos:");
        eventos.forEach(System.out::println);

        long totalParticipantes = eventos.stream()
                                         .flatMap(e -> e.getParticipantes().stream())
                                         .distinct()
                                         .count();
        System.out.println("\nTotal de participantes únicos: " + totalParticipantes);

        Map<String, List<Evento>> porCategoria = eventos.stream()
                                                        .collect(Collectors.groupingBy(Evento::getCategoria));
        System.out.println("\nEventos agrupados por categoría:");
        porCategoria.forEach((cat, lista) -> {
            System.out.println(cat + " -> " + lista);
        });

        Evento masGrande = eventos.stream()
                                  .max(Comparator.comparingInt(e -> e.getParticipantes().size()))
                                  .orElse(null);
        System.out.println("\nEvento con más participantes: " + masGrande);
    }
}

