import java.util.List;
import java.util.ArrayList;

public class SistemaEmpleadosMejorado {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoRegular("Ana", 3000));
        empleados.add(new EmpleadoComision("Juan", 2500, 10000, 5));
        empleados.add(new EmpleadoHoras("Pedro", 160, 20));

        for (Empleado emp : empleados) {
            emp.mostrarInfo();
            double salario = emp.calcularSalario();
            double bonificacion = (emp instanceof Bonificable) ? ((Bonificable) emp).calcularBonificacion() : 0;
            double impuesto = (emp instanceof Imponible) ? ((Imponible) emp).calcularImpuesto() : 0;

            double salarioFinal = salario + bonificacion - impuesto;
            System.out.println("Salario base: $" + salario);
            System.out.println("Bonificación: $" + bonificacion);
            System.out.println("Impuesto: $" + impuesto);
            System.out.println("Salario final: $" + salarioFinal);
            System.out.println("-------------------------");
        }
    }
}
