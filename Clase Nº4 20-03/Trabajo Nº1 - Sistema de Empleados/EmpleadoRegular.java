public class EmpleadoRegular implements Empleado {
    private String nombre;
    private double salarioBase;

    public EmpleadoRegular(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public double calcularSalario() { return salarioBase; }

    @Override
    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " - Salario: $" + salarioBase);
    }
}
