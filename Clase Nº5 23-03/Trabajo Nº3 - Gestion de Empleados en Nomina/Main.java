import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set<Empleado> empleados = new HashSet<>();
        empleados.add(new Empleado(1, "Ana", "IT"));
        empleados.add(new Empleado(1, "Ana", "Ventas")); // duplicado por id
        empleados.add(new Empleado(2, "Luis", "RRHH"));

        System.out.println("Empleados registrados: " + empleados.size());
        System.out.println(empleados);
    }
}
