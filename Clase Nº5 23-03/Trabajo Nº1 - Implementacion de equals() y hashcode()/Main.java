import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<Estudiante> estudiantes = new HashSet<>();

        estudiantes.add(new Estudiante(1, "Ana", "ana@email.com", Arrays.asList(8,9,7)));
        estudiantes.add(new Estudiante(1, "Ana", "ana@email.com", Arrays.asList(8,9,7)));
        estudiantes.add(new Estudiante(2, "Luis", "luis@email.com", Arrays.asList(6,7,8)));

        System.out.println("Cantidad de estudiantes en el Set: " + estudiantes.size());
        System.out.println("Contenido del Set: " + estudiantes);
    }
}
