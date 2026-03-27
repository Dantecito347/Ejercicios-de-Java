import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Empleado> empleados = Arrays.asList(
            new Empleado("Ana", "IT", 3500, 5),
            new Empleado("Luis", "Ventas", 3000, 3),
            new Empleado("María", "IT", 4000, 8),
            new Empleado("Pedro", "RRHH", 3200, 4),
            new Empleado("Sofía", "Ventas", 3100, 2)
        );

        List<Empleado> it = empleados.stream()
            .filter(e -> "IT".equals(e.getDepartamento()))
            .collect(Collectors.toList());
        System.out.println("IT: " + it);

        double promedio = empleados.stream()
            .mapToDouble(Empleado::getSalario)
            .average()
            .orElse(0.0);
        System.out.println("Salario promedio: " + promedio);

        Empleado maxSalario = empleados.stream()
            .max(Comparator.comparingDouble(Empleado::getSalario))
            .orElse(null);
        System.out.println("Empleado con mayor salario: " + maxSalario);

        Map<String, List<Empleado>> agrupados = empleados.stream()
            .collect(Collectors.groupingBy(Empleado::getDepartamento));
        System.out.println("Agrupados por departamento: " + agrupados);

        List<Empleado> senior = empleados.stream()
            .filter(e -> e.getAniosExperiencia() > 3 && e.getSalario() > 3000)
            .collect(Collectors.toList());
        System.out.println("Senior: " + senior);
    }
}
