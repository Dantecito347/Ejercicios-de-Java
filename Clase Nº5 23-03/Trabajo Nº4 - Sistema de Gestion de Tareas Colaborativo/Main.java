import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Tarea> listaTareas = new ArrayList<>();
        listaTareas.add(new Tarea("Implementar login", "Pendiente", 1));
        listaTareas.add(new Tarea("Diseñar interfaz", "Pendiente", 3));
        listaTareas.add(new Tarea("Configurar base de datos", "En progreso", 2));

        System.out.println("Tareas pendientes:");
        listaTareas.stream()
            .filter(t -> t.getEstado().equals("Pendiente"))
            .forEach(System.out::println);

        PriorityQueue<Tarea> cola = new PriorityQueue<>(Comparator.comparingInt(Tarea::getPrioridad));
        cola.addAll(listaTareas);

        System.out.println("Procesando tareas por prioridad:");
        while (!cola.isEmpty()) {
            System.out.println(cola.poll());
        }

        long completadas = listaTareas.stream().filter(t -> t.getEstado().equals("Completada")).count();
        long pendientes = listaTareas.stream().filter(t -> t.getEstado().equals("Pendiente")).count();
        long enProgreso = listaTareas.stream().filter(t -> t.getEstado().equals("En progreso")).count();

        System.out.println("Reporte de productividad:");
        System.out.println("Pendientes: " + pendientes);
        System.out.println("En progreso: " + enProgreso);
        System.out.println("Completadas: " + completadas);
    }
}

