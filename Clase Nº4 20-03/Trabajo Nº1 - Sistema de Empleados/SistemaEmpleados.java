import java.util.List;
import java.util.ArrayList;

public class SistemaEmpleados {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoRegular("Ana", 3000));
        empleados.add(new EmpleadoComision("Juan", 2500, 10000, 5));
        empleados.add(new EmpleadoHoras("Pedro", 160, 20));

        double totalNomina = 0;
        for (Empleado emp : empleados) {
            emp.mostrarInfo();
            totalNomina += emp.calcularSalario();
        }

        System.out.println("Total de nómina: $" + totalNomina);
    }
}
